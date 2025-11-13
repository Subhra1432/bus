package com.busberry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BusBerryApplication {
    public static void main(String[] args) {
        SpringApplication.run(BusBerryApplication.class, args);
    }
}

