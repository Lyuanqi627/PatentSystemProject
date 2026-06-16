package com.patent.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(scanBasePackages = {"com.patent.auth", "com.patent.common"})
@EnableDiscoveryClient
public class PatentAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatentAuthApplication.class, args);
    }
}
