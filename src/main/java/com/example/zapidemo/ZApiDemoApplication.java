package com.example.zapidemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.zapidemo.data.repositories")
public class ZApiDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZApiDemoApplication.class, args);
    }
}
