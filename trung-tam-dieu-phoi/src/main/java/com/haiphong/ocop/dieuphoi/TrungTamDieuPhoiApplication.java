package com.haiphong.ocop.dieuphoi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class TrungTamDieuPhoiApplication {
    public static void main(String[] args) {
        SpringApplication.run(TrungTamDieuPhoiApplication.class, args);
    }
}
