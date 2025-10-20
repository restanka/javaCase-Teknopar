package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Spring Boot Person Management API'ye hoş geldiniz!");
        response.put("status", "Çalışıyor");
        response.put("endpoints", "Aşağıdaki endpoint'leri kullanabilirsiniz:");
        response.put("/api/persons", "Tüm kişiler");
        response.put("/api/persons/by-profession/{name}", "Mesleğe göre kişiler");
        response.put("/api/persons/ahmet-professions", "Ahmet'lerin meslekleri");
        response.put("/api/persons/by-tc-prefix/{prefix}", "TC önekine göre kişiler");
        response.put("/api/professions", "Tüm meslekler");
        response.put("/h2-console", "H2 Database Console");
        return response;
    }
}
