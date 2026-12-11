package com.example.hello;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final Environment env;

    @Value("${app.message}")
    private String message;

    @Value("${app.market}")
    private String market;

    public HelloController(Environment env) {
        this.env = env;
    }

    @GetMapping("/")
    public String hello() {
        String activeProfiles = String.join(",", env.getActiveProfiles());
        return message + "  [market=" + market + ", activeProfile=" + activeProfiles + "]\n";
    }
}
