package com.example.app;

import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.Map;

@RestController
public class ApiController {

    @GetMapping("/")
    public String home() {
        String greet = System.getenv().getOrDefault("GREETING", "Student");
        return "Hello from " + greet;
    }

    @GetMapping("/health")
    public String health() {
        return "ok";
    }

    @GetMapping("/api/time")
    public Map<String, String> time() {
        return Map.of("time", Instant.now().toString());
    }

    @GetMapping("/api/echo")
    public Map<String, String> echo(@RequestParam String msg) {
        return Map.of("echo", msg);
    }
}
