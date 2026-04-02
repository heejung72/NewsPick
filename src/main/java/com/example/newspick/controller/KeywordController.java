package com.example.newspick.controller;

import com.example.newspick.domain.Keyword;
import com.example.newspick.security.KakaoOAuth2User;
import com.example.newspick.service.KeywordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/keywords")
@RequiredArgsConstructor
public class KeywordController {

    private final KeywordService keywordService;

    @GetMapping
    public List<Keyword> getAll(@AuthenticationPrincipal KakaoOAuth2User principal) {
        return keywordService.getByUser(principal.getUser());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Keyword add(@RequestParam String keyword,
                       @AuthenticationPrincipal KakaoOAuth2User principal) {
        return keywordService.add(keyword, principal.getUser());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id,
                       @AuthenticationPrincipal KakaoOAuth2User principal) {
        keywordService.delete(id, principal.getUser());
    }
}
