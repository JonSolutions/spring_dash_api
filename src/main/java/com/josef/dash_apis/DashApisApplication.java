package com.josef.dash_apis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static com.josef.dash_apis.DotenvLoader.loadEnv;

@SpringBootApplication
public class DashApisApplication {

    public static void main(String[] args) {
        loadEnv();
        SpringApplication.run(DashApisApplication.class, args);
    }
}
