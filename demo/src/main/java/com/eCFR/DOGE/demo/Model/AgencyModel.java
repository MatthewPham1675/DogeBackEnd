package com.eCFR.DOGE.demo.Model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
public class AgencyModel {
    @Id
    @GeneratedValue
    private  Long id;
    String name;
    String slug;

    @JsonIgnore
    @OneToMany(mappedBy = "agency", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    List<AgencyDetailsModel> details = new ArrayList<>();

    @Transient
    ArrayList<CfrReference> cfr_references = new ArrayList<>();

    @Transient
    ArrayList<AgencyModel> children = new ArrayList<>();

    boolean validated = false;


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(final String slug) {
        this.slug = slug;
    }

    public ArrayList<CfrReference> getCfr_references() {
        return cfr_references;
    }

    public void setCfr_references(ArrayList<CfrReference> cfr_references) {
        this.cfr_references = cfr_references;
    }

    public ArrayList<AgencyModel> getChildren() {
        return children;
    }

    public void setChildren(final ArrayList<AgencyModel> children) {
        this.children = children;
    }



    public boolean isValidated() {
        return validated;
    }

    public void setValidated(boolean validated) {
        this.validated = validated;
    }

    public List<AgencyDetailsModel> getDetails() {
        return details;
    }

    public void setDetails(ArrayList<AgencyDetailsModel> details) {
        this.details = details;
    }

    public void addDetails(AgencyDetailsModel detail){
        this.details.add(detail);
    }
    //    public ArrayList<AgencySubModel> getSubLists() {
//        return subLists;
//    }
//
//    public void setSubLists(ArrayList<AgencySubModel> subLists) {
//        this.subLists = subLists;
//    }



    @Override
    public String toString() {
//        StringBuilder cfrReferencesStr = new StringBuilder();
//        for (CfrReference cfrReference: cfr_references) {
//            cfrReferencesStr.append(String.format("\t%s", cfrReference.toString()));
//        }
        return String.format("Name: %s\nSlug:%s\n", name, slug);
    }
}