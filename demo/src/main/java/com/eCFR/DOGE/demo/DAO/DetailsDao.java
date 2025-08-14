package com.eCFR.DOGE.demo.DAO;

import java.util.Date;

public class DetailsDao {
    private long id;
    private long wordCount = 0;
    private long subCount = 0;
    private Date issueDate;

    public DetailsDao(long id, long wordCount, long subCount, Date issueDate) {
        this.id = id;
        this.wordCount = wordCount;
        this.subCount = subCount;
        this.issueDate = issueDate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }
}
