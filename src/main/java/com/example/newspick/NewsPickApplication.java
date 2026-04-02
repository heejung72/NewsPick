package com.example.newspick;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class NewsPickApplication {

    public static void main(String[] args) {
        SpringApplication.run(NewsPickApplication.class, args);
    }

}
