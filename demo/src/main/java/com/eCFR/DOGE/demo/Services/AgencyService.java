package com.eCFR.DOGE.demo.Services;

import com.eCFR.DOGE.demo.DAO.AgencyDao;
import com.eCFR.DOGE.demo.DAO.DetailsDao;
import com.eCFR.DOGE.demo.Model.AgencyDetailsModel;
import com.eCFR.DOGE.demo.Model.AgencyModel;
import com.eCFR.DOGE.demo.Model.AgencyResponse;
import com.eCFR.DOGE.demo.Repositories.AgencyRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.zip.CRC32;

@EnableScheduling
@Service
public class AgencyService extends BaseService<AgencyRepository> {
    private final DetailsService detailsService;
    private static final Logger log = LoggerFactory.getLogger(AgencyService.class);
    @Autowired
    public AgencyService(AgencyRepository repository, DetailsService detailsService) {
        super(repository);
        this.detailsService = detailsService;
        List<AgencyModel> agencyList = repository.findAll();
        if (agencyList.isEmpty()) {
          initDatabase();
        }
    }

    private void initDatabase(){

        List<AgencyDetailsModel> detailsList;
        try{
            AgencyResponse agencyResponse = this.getAgencies();
            for(AgencyModel agency: agencyResponse.getAgencies()){


                List<AgencyModel> children =agency.getChildren();
                Optional<AgencyModel> savedOpt = this.repository.findFirstByNameIs(agency.getName());
                AgencyModel saved = savedOpt.orElse(agency);

                //should later write functionality if somehow it did not save
                log.info("init details parent");
                AgencyDetailsModel details= detailsService.addDetailsByCfrReference(agency.getCfr_references(),saved);
                //checks if there are any children to save

                detailsList = saved.getDetails();
                if(detailsList.isEmpty() || detailsList.getLast().compare(details)){
                    details.setAgency(saved);
                    saved.addDetails(details);
                }
                log.info("Agency Saved");
                this.repository.save(saved);
                savedOpt = this.repository.findFirstByNameIs(agency.getName());
                saved = savedOpt.orElse(agency);
                this.verify(agency,saved);
                if(!children.isEmpty()){
                    for (AgencyModel child: children){
                        Optional<AgencyModel> savedChildOpt = this.repository.findFirstByNameIs(child.getName());
                        AgencyModel savedChild = savedChildOpt.orElse(child);
                        log.info("init details child");
                        AgencyDetailsModel childDetails = detailsService.addDetailsByCfrReference(child.getCfr_references(),savedChild);
                        detailsList = savedChild.getDetails();
                        if(detailsList.isEmpty() ){
                            childDetails.setAgency(savedChild);
                            savedChild.addDetails(childDetails);
                        }
                        log.info("Agency Saved");
                        this.repository.save(savedChild);
                        savedOpt = this.repository.findFirstByNameIs(child.getName());
                        savedChild = savedOpt.orElse(agency);
                        this.verify(child,savedChild );
                    }
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    //scheduled for once a week sunday
    @Scheduled(cron = "0 0 0 * *  SUN")
    public boolean refresh() {
        boolean changed = false;
        boolean detailsChanged =false;
        List<AgencyDetailsModel> detailsList;
        detailsService.refresh();
        try{
            AgencyResponse agencyResponse = this.getAgencies();
            AgencyModel saved = null;
            for(AgencyModel agency: agencyResponse.getAgencies()){

                Optional<AgencyModel> savedOpt = this.repository.findFirstByNameIs(agency.getName());
                List<AgencyModel> children =agency.getChildren();
                saved = savedOpt.orElse(agency);

                //should later write functionality if somehow it did not save
                log.info("refresh details parent");
                AgencyDetailsModel details= detailsService.addDetailsByCfrReference(agency.getCfr_references(),saved);
                detailsList = saved.getDetails();

                if(detailsList.isEmpty() || detailsList.getLast().compare(details)){
                    saved.addDetails(details);
                    changed=true;
                    detailsChanged = true;
                }
                if (savedOpt.isEmpty() || detailsChanged){
                    changed = true;
                    this.repository.save(agency);
                    saved = this.repository.findFirstByNameIs(agency.getName()).orElse(null);
                    this.verify(agency,saved);
                }
                detailsChanged = false;


                //checks if there are any children to save
                if(!children.isEmpty()){
                    for (AgencyModel child: children){
                        Optional<AgencyModel> savedOptChild = this.repository.findFirstByNameIs(agency.getName());
                        saved = savedOpt.orElse(child);
                        //should later write functionality if somehow it did not save
                        details= detailsService.addDetailsByCfrReference(agency.getCfr_references(),saved);
                        if(detailsList.isEmpty() || detailsList.getLast().compare(details)){
                            saved.addDetails(details);
                            changed=true;
                            detailsChanged = true;
                        }

                        detailsList = saved.getDetails();
                        if (savedOptChild.isEmpty() || detailsChanged){
                            this.repository.save(child);
                            saved = this.repository.findFirstByNameIs(agency.getName()).orElse(null);
                            this.verify(agency,saved);
                        }
                        detailsChanged =false;

                    }
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return changed;
    }
    private AgencyResponse getAgencies() throws JsonProcessingException {
            ResponseEntity<String> response = restTemplate.getForEntity(baseUrl + "/admin/v1/agencies.json", String.class);
            ObjectMapper mapper = new ObjectMapper();
            return  mapper.readValue(response.getBody(), AgencyResponse.class);
    }

    private void verify(AgencyModel agentOld, AgencyModel agent) {
        CRC32 crc = new CRC32();
        crc.update(agentOld.toString().getBytes());
        long checkSumOriginal = crc.getValue();
        crc.reset();

        crc.update(agent.toString().getBytes());
        if (checkSumOriginal == crc.getValue()){
            agent.setValidated(true);
            repository.save(agent);
        }
        //if it is not validated should really try saving it again

    }
    public Optional<AgencyModel> findByName(String name){
        return repository.findFirstByNameIs(name);
    }
    public List<AgencyModel> findAll(){
        log.info("find all called");
        return repository.findAll();
    }

    public List<AgencyDao> getLatestDetails(){
        try {
            ArrayList<AgencyDao> daos = new ArrayList<>();
            for (AgencyModel agency : findAll()) {
                daos.add(new AgencyDao(agency.getId(),agency.getName(), agency.getSlug(), agency.getDetails().getLast().getWordCount(), agency.getDetails().getLast().getSubCount(), agency.getDetails().getLast().getIssueDate()));
            }
            return daos;
        } catch (Exception e){
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public  List<DetailsDao> getHistoryOfDetails(long id) {
        try {
            ArrayList<DetailsDao> daos = new ArrayList<>();
            Optional<AgencyModel> opt = repository.findById(id);

            if (opt.isPresent()) {
                for(AgencyDetailsModel detail : opt.get().getDetails()){
                    daos.add(new DetailsDao(detail.getId(),detail.getSubCount(),detail.getWordCount(),detail.getIssueDate()));
                }
                return daos;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ArrayList<>();

    }
}
