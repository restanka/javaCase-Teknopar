package org.example.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Person Management API")
                        .version("1.0")
                        .description("""
                            ## Case Projesi: Kişi ve Meslek Yönetimi REST API
                            
                            ### 📋 Case Gereksinimleri:
                            - **JWT Authentication** ile güvenli REST API
                            - **3 Temel Endpoint**:
                              1. Mesleğe göre kişi listeleme
                              2. Ahmet isimli kişilerin meslek bilgileri
                              3. TC kimlik önekine göre kişi arama
                            - **Validasyon**: Boş/null kontrol, format, uzunluk
                            - **Sayfalama ve Sıralama** destegi
                            - **Swagger UI** dokümantasyonu
                            
                            ### 🔐 Test Kullanıcıları:
                            - **Admin**: `admin` / `admin123`
                            - **User**: `user` / `user123`
                            """)
                        .contact(new Contact()
                                .name("API Support")
                                .email("support@example.com")
                                .url("http://localhost:8080"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")))
                .addServersItem(new Server().url("http://localhost:8080").description("Development Server"))
                .components(new Components()
                        .addSecuritySchemes("bearer-jwt",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .in(SecurityScheme.In.HEADER)
                                        .name("Authorization")));
    }
}