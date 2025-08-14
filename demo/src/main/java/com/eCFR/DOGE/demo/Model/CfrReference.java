package com.eCFR.DOGE.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CfrReference {
    private String title = "";
    private String chapter = "";

    private String subtitle = "";
    private String part = "";
    private String subchapter = "";

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public String getPart() {
        return part;
    }

    public void setPart(String part) {
        this.part = part;
    }

    public String getSubchapter() {
        return subchapter;
    }

    public void setSubchapter(String subchapter) {
        this.subchapter = subchapter;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getChapter() {
        return chapter;
    }

    public void setChapter(String chapter) {
        this.chapter = chapter;
    }

    @Override
    public String toString() {
        return String.format("Title: %s\nChapter: %s\nSubtitle: %s\nPart: %s\nSubChapter: %s", this.title, this.chapter,this.subtitle,this.part, this.subchapter);
    }
}
