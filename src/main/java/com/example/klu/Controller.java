package com.example.klu;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/ms1")
public class Controller {

    @GetMapping("/test")
    public Mono<String> test() {
        int sleepTime = ThreadLocalRandom.current().nextInt(4500, 5500);
        System.out.println("MS1 handling request with delay: " + sleepTime + "ms");

        return Mono.delay(Duration.ofMillis(sleepTime))
                   .thenReturn("MS1 Success! Response time: " + sleepTime + "ms");
    }

    @GetMapping("/add")
    public Mono<String> add(@RequestParam("a") int a, @RequestParam("b") int b) {
        return Mono.just("MS1 Addition Result: " + (a + b));
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            String token = JWTUtility.generateToken(username);
            return token;
        }
        return "invalid username and password";
    }

    @GetMapping("/validate")
    public String validateToken(@RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        boolean valid = JWTUtility.validateToken(token);
        if (valid) {
            return "Token is Valid";
        } else {
            return "Token is Invalid or Expired";
        }
    }
}