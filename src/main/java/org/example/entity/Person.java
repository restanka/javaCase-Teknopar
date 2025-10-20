package org.example.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "persons")
@Data
public class Person {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "Ad boş olamaz")
        @Size(min = 2, max = 50, message = "Ad 2-50 karakter arasında olmalı")
        @Column(nullable = false)
        private String firstName;

        @NotBlank(message = "Soyad boş olamaz")
        @Size(min = 2, max = 50, message = "Soyad 2-50 karakter arasında olmalı")
        @Column(nullable = false)
        private String lastName;

        @NotBlank(message = "TC Kimlik No boş olamaz")
        @Pattern(regexp = "^[1-9][0-9]{10}$", message = "Geçersiz TC Kimlik No formatı (11 haneli olmalı)")
        @Column(unique = true, nullable = false)
        private String tcKimlikNo;

        @NotBlank(message = "Email boş olamaz")
        @Email(message = "Geçersiz email formatı")
        @Column(nullable = false)
        private String email;

        @NotNull(message = "Meslek boş olamaz")
        @ManyToOne
        @JoinColumn(name = "profession_id", nullable = false)
        @JsonBackReference
        private Profession profession;

        private LocalDateTime createdAt = LocalDateTime.now();

        // Boş constructor - JPA için gerekli
        public Person() {}

        // Kullanışlı constructor
        public Person(String firstName, String lastName, String tcKimlikNo, String email, Profession profession) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.tcKimlikNo = tcKimlikNo;
            this.email = email;
            this.profession = profession;
            this.createdAt = LocalDateTime.now();
        }

        // ID'siz constructor (create işlemleri için)
        public Person(String firstName, String lastName, String tcKimlikNo, String email) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.tcKimlikNo = tcKimlikNo;
            this.email = email;
            this.createdAt = LocalDateTime.now();
        }
}