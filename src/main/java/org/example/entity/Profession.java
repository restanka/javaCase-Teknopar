package org.example.entity;

import lombok.Data;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "professions")
@Data
public class Profession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Meslek adı boş olamaz")
    @Column(unique = true, nullable = false)
    private String name;

    private String description;

    // Bir mesleğe ait birçok kişi olabilir
    @OneToMany(mappedBy = "profession", cascade = CascadeType.ALL)
    private List<Person> persons = new ArrayList<>();

    // Boş constructor - JPA için gerekli
    public Profession() {}

    // Kullanışlı constructor
    public Profession(String name, String description) {
        this.name = name;
        this.description = description;
    }
}