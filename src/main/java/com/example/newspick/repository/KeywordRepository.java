package com.example.newspick.repository;

import com.example.newspick.domain.Keyword;
import com.example.newspick.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KeywordRepository extends JpaRepository<Keyword, Long> {
    List<Keyword> findByUser(User user);
    boolean existsByKeywordAndUser(String keyword, User user);
}
