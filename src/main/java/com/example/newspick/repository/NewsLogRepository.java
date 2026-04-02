package com.example.newspick.repository;

import com.example.newspick.domain.NewsLog;
import com.example.newspick.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsLogRepository extends JpaRepository<NewsLog, Long> {
    boolean existsByUrlAndUser(String url, User user);
}
