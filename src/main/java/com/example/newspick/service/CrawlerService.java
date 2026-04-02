package com.example.newspick.service;

import com.example.newspick.domain.NewsLog;
import com.example.newspick.domain.User;
import com.example.newspick.dto.NaverNewsResponse;
import com.example.newspick.repository.NewsLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CrawlerService {

    private final NaverNewsService naverNewsService;
    private final NewsLogRepository newsLogRepository;

    @Transactional
    public List<NaverNewsResponse.NewsItem> fetchNewNews(String keyword, User user) {
        NaverNewsResponse response = naverNewsService.searchNews(keyword);

        if (response == null || response.getItems() == null) {
            log.warn("키워드 '{}' 검색 결과 없음", keyword);
            return List.of();
        }

        List<NaverNewsResponse.NewsItem> newItems = response.getItems().stream()
                .filter(item -> !newsLogRepository.existsByUrlAndUser(item.getBestLink(), user))
                .toList();

        newItems.forEach(item ->
                newsLogRepository.save(NewsLog.of(item.getBestLink(), item.getCleanTitle(), user))
        );

        log.info("키워드 '{}' (유저: {}): 신규 뉴스 {}건", keyword, user.getNickname(), newItems.size());
        return newItems;
    }
}
