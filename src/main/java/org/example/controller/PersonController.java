package org.example.controller;

import org.example.entity.Person;
import org.example.entity.Profession;
import org.example.service.PersonService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.Parameter;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
@Tag(name = "2. Person Management", description = "Kişi yönetimi API - CASE ENDPOINT'LERİ")
@SecurityRequirement(name = "bearer-jwt")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @Operation(
            summary = "CASE 1: Mesleğe göre kişiler",
            description = "Belirli bir meslek grubuna ait kayıtlı kişilerin bilgilerini listeleyen endpoint"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Kişiler başarıyla getirildi"),
            @ApiResponse(responseCode = "404", description = "Meslek bulunamadı"),
            @ApiResponse(responseCode = "401", description = "Yetkisiz erişim")
    })
    @GetMapping("/by-profession/{professionName}")
    public ResponseEntity<Page<Person>> getPersonsByProfession(
            @Parameter(description = "Meslek adı", example = "Yazılım Geliştirici")
            @PathVariable String professionName,

            @Parameter(description = "Sayfa numarası (0'dan başlar)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Sayfa başına kayıt sayısı", example = "10")
            @RequestParam(defaultValue = "10") int size,

            @Parameter(description = "Sıralama alanı", example = "firstName")
            @RequestParam(defaultValue = "firstName") String sort) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        Page<Person> persons = personService.getPersonsByProfession(professionName, pageable);
        return ResponseEntity.ok(persons);
    }

    @Operation(
            summary = "CASE 2: Ahmet'lerin meslek bilgileri",
            description = "Adı 'Ahmet' olan kişilere ait meslek bilgilerini dönen sorgu"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Meslek bilgileri başarıyla getirildi"),
            @ApiResponse(responseCode = "401", description = "Yetkisiz erişim")
    })
    @GetMapping("/ahmet-professions")
    public ResponseEntity<List<Profession>> getProfessionsOfAhmet() {
        List<Profession> professions = personService.getProfessionsOfAhmet();
        return ResponseEntity.ok(professions);
    }

    @Operation(
            summary = "CASE 3: TC önekine göre kişiler",
            description = "T.C. kimlik numarası belirli bir önek ile başlayan kişilerin bilgilerini getiren endpoint"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Kişiler başarıyla getirildi"),
            @ApiResponse(responseCode = "401", description = "Yetkisiz erişim")
    })
    @GetMapping("/by-tc-prefix/{prefix}")
    public ResponseEntity<Page<Person>> getPersonsByTcPrefix(
            @Parameter(description = "TC kimlik numarası öneki", example = "12")
            @PathVariable String prefix,

            @Parameter(description = "Sayfa numarası (0'dan başlar)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Sayfa başına kayıt sayısı", example = "10")
            @RequestParam(defaultValue = "10") int size,

            @Parameter(description = "Sıralama alanı", example = "firstName")
            @RequestParam(defaultValue = "firstName") String sort) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        Page<Person> persons = personService.getPersonsByTcKimlikPrefix(prefix, pageable);
        return ResponseEntity.ok(persons);
    }

    @Operation(summary = "Tüm kişileri getir", description = "Sayfalanmış ve sıralanmış kişi listesi")
    @GetMapping
    public ResponseEntity<Page<Person>> getAllPersons(
            @Parameter(description = "Sayfa numarası") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Sayfa başına kayıt sayısı") @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("firstName"));
        Page<Person> persons = personService.getAllPersons(pageable);
        return ResponseEntity.ok(persons);
    }

    @Operation(summary = "Yeni kişi oluştur", description = "Validasyonlu kişi kaydı")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Kişi başarıyla oluşturuldu"),
            @ApiResponse(responseCode = "400", description = "Validasyon hatası"),
            @ApiResponse(responseCode = "409", description = "TC kimlik no zaten kayıtlı")
    })
    @PostMapping
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        Person savedPerson = personService.createPerson(person);
        return ResponseEntity.ok(savedPerson);
    }
}