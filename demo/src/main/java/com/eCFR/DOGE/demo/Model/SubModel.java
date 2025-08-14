package com.eCFR.DOGE.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;


@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
public class SubModel {
    @Id
    @GeneratedValue
    private  Long id;
    private Date date;
    private Date amendment_date;
    private Date issue_date;
    private String identifier;
    private  String name;
    private  String part;
    private boolean substantive;
    private boolean removed;
    private String subpart;
    private String title;

    private ArrayList<String> agencies;

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Date getAmendment_date() {
        return amendment_date;
    }

    public void setAmendment_date(Date amendment_date) {
        this.amendment_date = amendment_date;
    }

    public Date getIssue_date() {
        return issue_date;
    }

    public void setIssue_date(Date issue_date) {
        this.issue_date = issue_date;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPart() {
        return part;
    }

    public void setPart(String part) {
        this.part = part;
    }

    public boolean isSubstantive() {
        return substantive;
    }

    public void setSubstantive(boolean substantive) {
        this.substantive = substantive;
    }

    public boolean isRemoved() {
        return removed;
    }

    public void setRemoved(boolean removed) {
        this.removed = removed;
    }

    public String getSubpart() {
        return subpart;
    }

    public void setSubpart(String subpart) {
        this.subpart = subpart;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ArrayList<String> getAgencies() {
        return agencies;
    }

    public void setAgencies(ArrayList<String> agencies) {
        this.agencies = agencies;
    }
}
