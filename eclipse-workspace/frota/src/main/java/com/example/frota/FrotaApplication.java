package com.example.frota;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.example.frota")
@EnableJpaRepositories("com.example.frota")
public class FrotaApplication {
    public static void main(String[] args) {
        SpringApplication.run(FrotaApplication.class, args);
    }
}
