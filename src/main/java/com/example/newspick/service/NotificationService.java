package com.example.newspick.service;

import com.example.newspick.domain.User;
import com.example.newspick.dto.NaverNewsResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.util.List;

@Slf4j
@Service
public class NotificationService {

    private final RestClient restClient = RestClient.builder()
            .baseUrl("https://kapi.kakao.com")
            .build();

    public void sendNewsToKakao(User user, String keyword, List<NaverNewsResponse.NewsItem> newsItems) {
        if (newsItems.isEmpty()) {
            return;
        }

        String messageText = buildMessage(keyword, newsItems);
        String templateJson = buildTemplateJson(messageText, newsItems.get(0).getBestLink());

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("template_object", templateJson);

        try {
            restClient.post()
                    .uri("/v2/api/talk/memo/default/send")
                    .header("Authorization", "Bearer " + user.getAccessToken())
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .body(body)
                    .retrieve()
                    .toBodilessEntity();

            log.info("카카오톡 전송 완료 - 유저: {}, 키워드: '{}', {}건", user.getNickname(), keyword, newsItems.size());
        } catch (Exception e) {
            log.error("카카오톡 전송 실패 - 유저: {}, 키워드: '{}': {}", user.getNickname(), keyword, e.getMessage());
        }
    }

    private String buildMessage(String keyword, List<NaverNewsResponse.NewsItem> items) {
        StringBuilder sb = new StringBuilder();
        sb.append("📰 [newsPick] ").append(keyword).append(" 뉴스\n");
        sb.append("━━━━━━━━━━━━━━━━━━\n\n");

        for (int i = 0; i < items.size(); i++) {
            NaverNewsResponse.NewsItem item = items.get(i);
            sb.append(i + 1).append(". ").append(item.getCleanTitle()).append("\n");
            sb.append("   🔗 ").append(item.getBestLink()).append("\n\n");
        }

        return sb.toString().trim();
    }

    private String buildTemplateJson(String text, String linkUrl) {
        String escapedText = text
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");

        return String.format(
                "{\"object_type\":\"text\",\"text\":\"%s\",\"link\":{\"web_url\":\"%s\",\"mobile_web_url\":\"%s\"}}",
                escapedText, linkUrl, linkUrl
        );
    }
}
