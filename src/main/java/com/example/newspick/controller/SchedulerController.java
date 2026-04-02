package com.example.newspick.controller;

import com.example.newspick.scheduler.NewsScheduler;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/scheduler")
@RequiredArgsConstructor
public class SchedulerController {

    private final NewsScheduler newsScheduler;

    // 수동으로 뉴스 클리핑 즉시 실행
    @PostMapping("/run")
    public String run() {
        newsScheduler.runDailyNewsClip();
        return "뉴스 클리핑이 실행됐습니다.";
    }
}
