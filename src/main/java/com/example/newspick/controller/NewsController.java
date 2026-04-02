package com.example.newspick.controller;

import com.example.newspick.dto.NaverNewsResponse;
import com.example.newspick.service.NaverNewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// 브라우저 확인 테스트 용
@RestController
@RequiredArgsConstructor
public class NewsController {

    private final NaverNewsService naverNewsService;

    @GetMapping("/api/news")
    public NaverNewsResponse getNews(@RequestParam String keyword) {
        return naverNewsService.searchNews(keyword);
    }
}
