package com.eCFR.DOGE.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Date;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SubResponse {


        @JsonProperty("content_versions")
        List<SubModel> contentVersions;

        Meta meta;

        public Meta getMeta() {
            return meta;
        }

        public void setMeta(Meta meta) {
            this.meta = meta;
        }

        public List<SubModel> getContentVersions() {
            return contentVersions;
        }

        public void setContentVersions(final List<SubModel> contentVersions) {
            this.contentVersions = contentVersions;
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Meta {
            @JsonProperty("latest_issue_date")
            Date latestIssueDate;

            @JsonProperty("result_count")
            int resultCount;
            public Date getLatestIssueDate() {
                return latestIssueDate;
            }

            public void setLatestIssueDate(Date latestIssueDate) {
                this.latestIssueDate = latestIssueDate;
            }

            public int getResultCount() {
                return resultCount;
            }

            public void setResultCount(int resultCount) {
                this.resultCount = resultCount;
            }
        }

}
