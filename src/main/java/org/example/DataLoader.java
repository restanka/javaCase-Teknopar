package org.example;

import org.example.controller.AuthController;
import org.example.entity.Profession;
import org.example.entity.Person;
import org.example.entity.User;
import org.example.entity.Role;
import org.example.service.ProfessionService;
import org.example.service.PersonService;
import org.example.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProfessionService professionService;
    private final PersonService personService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(ProfessionService professionService,
                      PersonService personService,
                      UserService userService,
                      PasswordEncoder passwordEncoder) {
        this.professionService = professionService;
        this.personService = personService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Test kullanıcıları oluştur
        createTestUsers();

        // Örnek meslekler oluştur
        Profession developer = new Profession("Yazılım Geliştirici", "Yazılım kodlama işleri");
        Profession doctor = new Profession("Doktor", "Sağlık hizmetleri");
        Profession teacher = new Profession("Öğretmen", "Eğitim hizmetleri");

        professionService.createProfession(developer);
        professionService.createProfession(doctor);
        professionService.createProfession(teacher);

        // Örnek kişiler oluştur
        createTestPersons(developer, doctor, teacher);

        System.out.println("✅ Örnek veriler yüklendi!");
        System.out.println("👤 Test kullanıcıları:");
        System.out.println("   - admin / admin123 (ADMIN)");
        System.out.println("   - user / user123 (USER)");
    }

    private void createTestUsers() {
        // Admin kullanıcı
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword("admin123");
        admin.setEmail("admin@example.com");
        admin.setRole(Role.ROLE_ADMIN);
        userService.createUser(convertToRegisterRequest(admin));

        // Normal kullanıcı
        User user = new User();
        user.setUsername("user");
        user.setPassword("user123");
        user.setEmail("user@example.com");
        user.setRole(Role.ROLE_USER);
        userService.createUser(convertToRegisterRequest(user));
    }

    private AuthController.RegisterRequest convertToRegisterRequest(User user) {
        AuthController.RegisterRequest request = new AuthController.RegisterRequest();
        request.setUsername(user.getUsername());
        request.setPassword(user.getPassword());
        request.setEmail(user.getEmail());
        request.setRole(user.getRole().name().replace("ROLE_", ""));
        return request;
    }

    private void createTestPersons(Profession developer, Profession doctor, Profession teacher) {
        // Ahmet isimli kişiler - CASE 2 için
        personService.createPerson(new Person("Ahmet", "Yılmaz", "12345678901", "ahmet@email.com", developer));
        personService.createPerson(new Person("Ahmet", "Kaya", "12345678902", "ahmetk@email.com", doctor));

        // Farklı isimlerde kişiler
        personService.createPerson(new Person("Mehmet", "Demir", "12345678903", "mehmet@email.com", teacher));
        personService.createPerson(new Person("Ayşe", "Şahin", "12345678904", "ayse@email.com", developer));

        // TC'si 12 ile başlayan kişiler - CASE 3 için
        personService.createPerson(new Person("Ali", "Öztürk", "12045678905", "ali@email.com", doctor));
        personService.createPerson(new Person("Zeynep", "Arslan", "12045678906", "zeynep@email.com", teacher));
    }
}