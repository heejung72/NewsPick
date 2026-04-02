package com.example.newspick.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "url"}))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class NewsLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 1000)
    private String url;

    @Column(length = 500)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private LocalDateTime sentAt;

    public static NewsLog of(String url, String title, User user) {
        NewsLog log = new NewsLog();
        log.url = url;
        log.title = title;
        log.user = user;
        log.sentAt = LocalDateTime.now();
        return log;
    }
}
