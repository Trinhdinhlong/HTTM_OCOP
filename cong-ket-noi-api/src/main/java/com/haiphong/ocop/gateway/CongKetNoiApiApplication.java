package com.haiphong.ocop.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CongKetNoiApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(CongKetNoiApiApplication.class, args);
    }
}
