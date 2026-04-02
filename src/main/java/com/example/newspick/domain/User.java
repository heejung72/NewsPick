package com.example.newspick.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String kakaoId;

    private String nickname;

    @Column(length = 1000)
    private String accessToken; // 카카오톡 메시지 전송용

    private LocalDateTime createdAt;

    public static User of(String kakaoId, String nickname, String accessToken) {
        User u = new User();
        u.kakaoId = kakaoId;
        u.nickname = nickname;
        u.accessToken = accessToken;
        u.createdAt = LocalDateTime.now();
        return u;
    }

    public void update(String nickname, String accessToken) {
        this.nickname = nickname;
        this.accessToken = accessToken;
    }
}
