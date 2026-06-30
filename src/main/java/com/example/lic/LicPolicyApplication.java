package com.example.lic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class LicPolicyApplication {
    public static void main(String[] args) {
        SpringApplication.run(LicPolicyApplication.class, args);
    }
}
