package com.eCFR.DOGE.demo.DAO;

import java.util.Date;

public class AgencyDao {
    private long id;
    private String name;
    private String slug;
    private long wordCount = 0;
    private long subCount = 0;
    private Date issueDate;

    public AgencyDao(Long id,String name, String slug, long wordCount, long subCount, Date issueDate) {
        this.name = name;
        this.slug = slug;
        this.wordCount = wordCount;
        this.subCount = subCount;
        this.issueDate = issueDate;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public long getWordCount() {
        return wordCount;
    }

    public void setWordCount(long wordCount) {
        this.wordCount = wordCount;
    }

    public long getSubCount() {
        return subCount;
    }

    public void setSubCount(long subCount) {
        this.subCount = subCount;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
