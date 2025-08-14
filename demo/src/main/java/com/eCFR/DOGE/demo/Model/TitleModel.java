package com.eCFR.DOGE.demo.Model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;

@Entity
public class TitleModel {
    @Id
    private Long number;
    private String name;
    private LocalDate latest_amended_on;
    private LocalDate latest_issue_date;
    private LocalDate up_to_date_as_of;
    private boolean reserved;
    @OneToMany(mappedBy="title", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private ArrayList<SubModel> subs;

    public TitleModel(long number, String name, LocalDate latest_amended_on, LocalDate latest_issue_date, boolean reserved, LocalDate up_to_date_as_of) {
        this.number = number;
        this.name = name;
        this.latest_amended_on = latest_amended_on;
        this.latest_issue_date = latest_issue_date;
        this.reserved = reserved;
        this.up_to_date_as_of = up_to_date_as_of;
    }

    public long getNumber() {
        return number;
    }

    public void setNumber(long number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getLatest_issue_date() {
        return latest_issue_date;
    }

    public void setLatest_issue_date(LocalDate latest_issue_date) {
        this.latest_issue_date = latest_issue_date;
    }

    public LocalDate getLatest_amended_on() {
        return latest_amended_on;
    }

    public void setLatest_amended_on(LocalDate latest_amended_on) {
        this.latest_amended_on = latest_amended_on;
    }

    public LocalDate getUp_to_date_as_of() {
        return up_to_date_as_of;
    }

    public void setUp_to_date_as_of(LocalDate up_to_date_as_of) {
        this.up_to_date_as_of = up_to_date_as_of;
    }

    public boolean isReserved() {
        return reserved;
    }

    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }

    public ArrayList<SubModel> getSubs() {
        return subs;
    }

    public void setSubs(ArrayList<SubModel> subs) {
        this.subs = subs;
    }
//    public void addSubs(Sub sub) {
//        getSubs().add(sub);
//    }
//
//    public void removeSubs(Sub sub){
//        getSubs().removeIf(sub.);
//    }
}
