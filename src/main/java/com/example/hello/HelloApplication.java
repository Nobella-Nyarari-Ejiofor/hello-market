package com.example.hello;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HelloApplication {

    private static final Logger log = LoggerFactory.getLogger(HelloApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(HelloApplication.class, args);
    }

    // Prints the market message once, at STARTUP, so you see it in the logs.
    @Bean
    CommandLineRunner showMarket(@Value("${app.message}") String message,
                                 @Value("${app.market}") String market) {
        return args -> log.info("STARTUP >>> market={} message=\"{}\"", market, message);
    }
}
