package org.example.service;

import org.example.entity.Person;
import org.example.entity.Profession;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.PersonRepository;
import org.example.repository.ProfessionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PersonService {

    private final PersonRepository personRepository;
    private final ProfessionRepository professionRepository;

    public PersonService(PersonRepository personRepository, ProfessionRepository professionRepository) {
        this.personRepository = personRepository;
        this.professionRepository = professionRepository;
    }

    // ✅ CASE 1: Belirli meslek grubuna ait kişiler
    public Page<Person> getPersonsByProfession(String professionName, Pageable pageable) {
        Profession profession = professionRepository.findByName(professionName);
        if (profession == null) {
            throw new ResourceNotFoundException("Meslek bulunamadı: " + professionName);
        }
        return personRepository.findByProfessionName(professionName, pageable);
    }

    // ✅ CASE 2: Adı "Ahmet" olan kişilerin meslek bilgileri
    public List<Profession> getProfessionsOfAhmet() {
        return personRepository.findProfessionsByFirstNameAhmet();
    }

    // ✅ CASE 3: TC kimlik numarası belirli önek ile başlayan kişiler
    public Page<Person> getPersonsByTcKimlikPrefix(String prefix, Pageable pageable) {
        return personRepository.findByTcKimlikNoStartingWith(prefix, pageable);
    }

    // Tüm kişileri getir (sayfalı)
    public Page<Person> getAllPersons(Pageable pageable) {
        return personRepository.findAll(pageable);
    }

    // Yeni kişi oluştur
    public Person createPerson(Person person) {
        // TC kimlik no kontrolü - 409 Conflict
        if (personRepository.existsByTcKimlikNo(person.getTcKimlikNo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Bu TC kimlik numarası zaten kayıtlı: " + person.getTcKimlikNo());
        }

        // Meslek var mı kontrol et - 404 Not Found
        if (person.getProfession().getId() != null) {
            Profession profession = professionRepository.findById(person.getProfession().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Meslek bulunamadı: " + person.getProfession().getId()));
            person.setProfession(profession);
        }

        return personRepository.save(person);
    }

    // ID'ye göre kişi bul
    public Person getPersonById(Long id) {
        return personRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kişi bulunamadı: " + id));
    }

    // TC kimlik no ile kişi bul
    public Person getPersonByTcKimlikNo(String tcKimlikNo) {
        return personRepository.findByTcKimlikNo(tcKimlikNo)
                .orElseThrow(() -> new ResourceNotFoundException("TC Kimlik No ile kişi bulunamadı: " + tcKimlikNo));
    }
}