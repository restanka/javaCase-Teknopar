package org.example.repository;

import org.example.entity.Person;
import org.example.entity.Profession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    // ✅ CASE 1: Belirli meslek grubuna ait kişiler
    Page<Person> findByProfessionName(String professionName, Pageable pageable);

    // ✅ CASE 2: Adı "Ahmet" olan kişilerin meslek bilgileri
    @Query("SELECT DISTINCT p.profession FROM Person p WHERE p.firstName = 'Ahmet'")
    List<Profession> findProfessionsByFirstNameAhmet();

    // ✅ CASE 3: TC kimlik numarası belirli önek ile başlayan kişiler
    Page<Person> findByTcKimlikNoStartingWith(String prefix, Pageable pageable);

    // Ek sorgular
    List<Person> findByFirstName(String firstName);
    boolean existsByTcKimlikNo(String tcKimlikNo);
    Optional<Person> findByTcKimlikNo(String tcKimlikNo);
}