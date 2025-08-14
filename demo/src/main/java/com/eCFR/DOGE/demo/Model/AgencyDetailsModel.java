package com.eCFR.DOGE.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.Date;

@Entity
public class AgencyDetailsModel {
    @Id
    @GeneratedValue()
    private  Long id;


    @ManyToOne
    @JoinColumn(name = "agencyId", referencedColumnName = "id")
    private AgencyModel agency;

    public AgencyDetailsModel() {
    }

    private long wordCount = 0;

    private long subCount = 0;
    private final Date issueDate = new Date();

    @JsonIgnore
    private boolean latest = true;

    public Long getId() {
        return id;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public long getWordCount() {
        return wordCount;
    }

    public void setWordCount(long wordCount) {
        this.wordCount = wordCount;
    }

    public boolean isLatest() {
        return latest;
    }

    public void setLatest(boolean latest) {
        this.latest = latest;
    }

    public long getSubCount() {
        return subCount;
    }

    public void setSubCount(long subCount) {
        this.subCount = subCount;
    }

    public AgencyModel getAgency() {
        return agency;
    }

    public void setAgency(AgencyModel agency) {
        this.agency = agency;
    }

    public boolean compare(AgencyDetailsModel other){
        return other.getSubCount() == this.subCount && other.getWordCount() == this.wordCount;
    }
}
