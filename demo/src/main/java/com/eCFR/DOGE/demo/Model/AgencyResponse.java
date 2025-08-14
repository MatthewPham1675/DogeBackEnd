package com.eCFR.DOGE.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AgencyResponse  {

    List<AgencyModel> agencies;

    public List<AgencyModel> getAgencies() {
        return agencies;
    }

    public void setAgencies(final List<AgencyModel> agencies) {
        this.agencies = agencies;
    }
}
