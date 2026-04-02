package com.example.newspick.controller;

import com.example.newspick.security.KakaoOAuth2User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

    @GetMapping("/me")
    public Map<String, String> me(@AuthenticationPrincipal KakaoOAuth2User principal) {
        return Map.of("nickname", principal.getUser().getNickname());
    }
}
