package org.example.controller;

import org.example.entity.Profession;
import org.example.service.ProfessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/api/professions")
@Tag(name = "3. Profession Management", description = "Meslek yönetimi API")
@SecurityRequirement(name = "bearer-jwt")
public class ProfessionController {

    private final ProfessionService professionService;

    public ProfessionController(ProfessionService professionService) {
        this.professionService = professionService;
    }

    @Operation(summary = "Tüm meslekleri getir", description = "Sistemde kayıtlı tüm mesleklerin listesi")
    @GetMapping
    public ResponseEntity<List<Profession>> getAllProfessions() {
        List<Profession> professions = professionService.getAllProfessions();
        return ResponseEntity.ok(professions);
    }

    @Operation(summary = "Yeni meslek oluştur", description = "Admin yetkisi gerektirir")
    @PostMapping
    public ResponseEntity<Profession> createProfession(@RequestBody Profession profession) {
        Profession savedProfession = professionService.createProfession(profession);
        return ResponseEntity.ok(savedProfession);
    }
}