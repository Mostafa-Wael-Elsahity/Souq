package com.phoenix.Souq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.phoenix.Souq")
public class SouqApplication {

    public static void main(String[] args) {
        SpringApplication.run(SouqApplication.class, args);
    }

}
