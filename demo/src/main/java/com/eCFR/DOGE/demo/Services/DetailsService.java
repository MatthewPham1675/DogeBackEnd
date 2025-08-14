package com.eCFR.DOGE.demo.Services;

import com.eCFR.DOGE.demo.DAO.AgencyDao;
import com.eCFR.DOGE.demo.Model.*;
import com.eCFR.DOGE.demo.Repositories.AgencyDetailRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Service
public class DetailsService extends BaseService<AgencyDetailRepository> {

    private static final Logger log = LoggerFactory.getLogger(DetailsService.class);
    private HashMap<String,Long> dictionary= new HashMap<>();
    @Autowired
    public DetailsService(AgencyDetailRepository repository) {
        super(repository);
    }

    public List<AgencyDetailsModel> getHistoryOfDetails(long agencyID){
        log.info("Get history of details by agency ID" + agencyID);
        return repository.findByAgencyIdOrderByIssueDateDesc(agencyID).get();
    }

    public AgencyDetailsModel addDetailsByCfrReference(ArrayList<CfrReference> cfrList, AgencyModel agency){
        AgencyDetailsModel details = new AgencyDetailsModel();
        for (CfrReference cfr : cfrList){
            StringBuilder urlParameters = new StringBuilder();
            boolean addedUrlParameter = false;

            if (cfr.getChapter().isEmpty()) {
                urlParameters.append("chapter=").append(cfr.getChapter());
                addedUrlParameter = true;
            }
            if (cfr.getSubtitle().isEmpty()) {
                if (addedUrlParameter) {
                    urlParameters.append("&");
                }
                urlParameters.append("subtitle=").append(cfr.getSubtitle());
                addedUrlParameter = true;
            }
            if (cfr.getPart().isEmpty()) {
                if (addedUrlParameter) {
                    urlParameters.append("&");
                }
                urlParameters.append("part=").append(cfr.getPart());
                addedUrlParameter = true;
            }
            if (!cfr.getSubchapter().isEmpty()) {
                if (addedUrlParameter) {
                    urlParameters.append("&");
                }
                urlParameters.append("subchapter=").append(cfr.getSubchapter());
            }
            log.info("Got xml for:" + agency.getId());
            String query = String.format(this.baseUrl + "/versioner/v1/versions/title-%s.json%s",cfr.getTitle(),urlParameters);
            ResponseEntity<String> response = restTemplate.getForEntity(query, String.class);
            ObjectMapper mapper = new ObjectMapper();
            try {
                SubResponse subResponse = mapper.readValue(response.getBody(), SubResponse.class);
                Date latestIssue = subResponse.getMeta().getLatestIssueDate();
                details = populateDetails(details,cfr,latestIssue,urlParameters);
                details.setSubCount(details.getSubCount() + subResponse.getMeta().getResultCount());

            } catch (Exception e){
                e.printStackTrace();
            }
        }

        return details;

    }

    public void refresh(){
        this.dictionary = new HashMap<>();
    }
    public AgencyDetailsModel populateDetails(AgencyDetailsModel details, CfrReference cfr, Date date,StringBuilder urlParameters){
        log.info("Counting details");
        LocalDate localLatestIssueDate = date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
        String formattedLatestIssueDate = localLatestIssueDate.format(DateTimeFormatter.ISO_LOCAL_DATE);
        String url= String.format("https://www.ecfr.gov/api/versioner/v1/full/%s/title-%s.xml?%s", formattedLatestIssueDate, cfr.getTitle(), urlParameters);
        if(dictionary.containsKey(url)){
            details.setWordCount(dictionary.get(url));
        } else {
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            String xml = response.getBody();
            xml = xml.replaceAll("<[^>]+>", "");
            details.setWordCount(details.getWordCount() + xml.split(" ").length);
            dictionary.put(url, details.getWordCount());
        }

        log.info("Counting done");
        return details;
    }
}
