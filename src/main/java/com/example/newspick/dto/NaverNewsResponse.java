package com.example.newspick.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class NaverNewsResponse {

    private List<NewsItem> items;

    @Data
    public static class NewsItem {
        private String title;

        @JsonProperty("originallink")
        private String originalLink;

        private String link;
        private String description;

        @JsonProperty("pubDate")
        private String pubDate;

        // HTML 태그 제거 후 제목 반환
        public String getCleanTitle() {
            return title == null ? "" : title.replaceAll("<[^>]+>", "").replace("&quot;", "\"");
        }

        // HTML 태그 제거 후 설명 반환
        public String getCleanDescription() {
            return description == null ? "" : description.replaceAll("<[^>]+>", "").replace("&quot;", "\"");
        }

        // 원문 링크가 있으면 원문, 없으면 네이버 링크
        public String getBestLink() {
            return (originalLink != null && !originalLink.isBlank()) ? originalLink : link;
        }
    }
}
