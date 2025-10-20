package org.example.service;

import org.example.entity.Profession;
import org.example.repository.ProfessionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProfessionService {

    private final ProfessionRepository professionRepository;

    // Constructor Injection - Spring otomatik enjekte eder
    public ProfessionService(ProfessionRepository professionRepository) {
        this.professionRepository = professionRepository;
    }

    // Tüm meslekleri getir
    public List<Profession> getAllProfessions() {
        return professionRepository.findAll();
    }

    // Meslek oluştur
    public Profession createProfession(Profession profession) {
        return professionRepository.save(profession);
    }

    // ID'ye göre meslek bul
    public Profession getProfessionById(Long id) {
        return professionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Meslek bulunamadı: " + id));
    }

    // Meslek adına göre bul
    public Profession getProfessionByName(String name) {
        return professionRepository.findByName(name);
    }
}