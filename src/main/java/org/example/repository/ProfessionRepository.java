package org.example.repository;

import org.example.entity.Profession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessionRepository extends JpaRepository<Profession, Long> {

    // Meslek adına göre bulma
    Profession findByName(String name);

    // Meslek adı var mı kontrol etme
    boolean existsByName(String name);
}