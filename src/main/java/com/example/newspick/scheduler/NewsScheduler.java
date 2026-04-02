package com.example.newspick.scheduler;

import com.example.newspick.domain.Keyword;
import com.example.newspick.domain.User;
import com.example.newspick.dto.NaverNewsResponse;
import com.example.newspick.repository.UserRepository;
import com.example.newspick.service.CrawlerService;
import com.example.newspick.service.KeywordService;
import com.example.newspick.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class NewsScheduler {

    private final UserRepository userRepository;
    private final KeywordService keywordService;
    private final CrawlerService crawlerService;
    private final NotificationService notificationService;

    @Scheduled(cron = "0 0 8 * * *") // 매일 08:00
    public void runDailyNewsClip() {
        log.info("뉴스 클리핑 시작");

        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            log.info("등록된 유저 없음. 스케줄러 종료.");
            return;
        }

        for (User user : users) {
            List<Keyword> keywords = keywordService.getByUser(user);
            if (keywords.isEmpty()) continue;

            for (Keyword kw : keywords) {
                List<NaverNewsResponse.NewsItem> newItems = crawlerService.fetchNewNews(kw.getKeyword(), user);
                notificationService.sendNewsToKakao(user, kw.getKeyword(), newItems);
            }
        }

        log.info("뉴스 클리핑 완료. 처리 유저 수: {}", users.size());
    }
}
