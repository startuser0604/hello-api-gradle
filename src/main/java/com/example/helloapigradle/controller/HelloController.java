package com.example.hello_api_gradle.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public Map<String, Object> hello() {
        Map<String, Object> response = new HashMap<>();
        ZonedDateTime koreaTime = ZonedDateTime.now(java.time.ZoneId.of("Asia/Seoul"));
        response.put("koreaTime", koreaTime.toString());
        response.put("timestamp", System.currentTimeMillis());
        response.put("message", "Hello, World!");
        return response;
    }
}

