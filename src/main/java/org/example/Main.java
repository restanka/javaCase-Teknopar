package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);

        System.out.println("✅ Spring Boot uygulaması başlatıldı!");
        System.out.println("🌐 http://localhost:8080 adresinden erişebilirsiniz");
        System.out.println("🌐 http://localhost:8080/swagger-ui/index.html#/ adresinden swaggera erişebilirsiniz");
    }
}