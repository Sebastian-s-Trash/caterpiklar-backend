package com.atlassian.platform;

import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableJpaAuditing
@SpringBootApplication
public class U20241e179Application {

    public static void main(String[] args) {
        SpringApplication.run(U20241e179Application.class, args);
    }

}
