package com.pub.mesa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsMesaApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsMesaApplication.class, args);
    }
}
