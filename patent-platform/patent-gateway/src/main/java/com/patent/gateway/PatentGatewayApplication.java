package com.patent.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PatentGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatentGatewayApplication.class, args);
    }
}
