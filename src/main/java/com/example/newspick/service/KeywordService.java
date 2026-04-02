package com.example.newspick.service;

import com.example.newspick.domain.Keyword;
import com.example.newspick.domain.User;
import com.example.newspick.repository.KeywordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class KeywordService {

    private final KeywordRepository keywordRepository;

    public List<Keyword> getByUser(User user) {
        return keywordRepository.findByUser(user);
    }

    @Transactional
    public Keyword add(String keyword, User user) {
        if (keywordRepository.existsByKeywordAndUser(keyword, user)) {
            throw new IllegalArgumentException("이미 등록된 키워드입니다: " + keyword);
        }
        return keywordRepository.save(Keyword.of(keyword, user));
    }

    @Transactional
    public void delete(Long id, User user) {
        Keyword keyword = keywordRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("키워드를 찾을 수 없습니다."));
        if (!keyword.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("삭제 권한이 없습니다.");
        }
        keywordRepository.deleteById(id);
    }
}
