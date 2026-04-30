package com.eucl.prepaid;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PrepaidTokensBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrepaidTokensBackendApplication.class, args);
    }
}
