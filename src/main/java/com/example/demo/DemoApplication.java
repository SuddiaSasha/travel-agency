package com.example.demo;

import com.example.demo.entities.Country;
import com.example.demo.entities.Hotel;
import com.example.demo.repositories.CountryRepository;
import com.example.demo.repositories.HotelRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.demo.entities.Manager;
import com.example.demo.repositories.ManagerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDate;

import java.util.TimeZone;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        System.setProperty("user.timezone", "UTC");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        SpringApplication.run(DemoApplication.class, args);
    }

    @PostConstruct
    public void init() {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        System.out.println("Spring Boot TimeZone set to UTC");
    }

    @Bean
    public CommandLineRunner testDrive(CountryRepository countryRepo, HotelRepository hotelRepo,
                                       ManagerRepository managerRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            if (countryRepo.count() == 0) {
                Country ukraine = new Country();
                ukraine.setName("Україна");
                ukraine.setVisaRequired(false);
                countryRepo.save(ukraine);

                Hotel hotel = new Hotel();
                hotel.setName("Буковель Палас");
                hotel.setStars(5);
                hotel.setAddress("с. Поляниця, вул. Карпатська 1");
                hotel.setCountry(ukraine);
                hotelRepo.save(hotel);
                System.out.println(">>> Дані ініціалізовано вперше!");
            }

            if (managerRepo.count() == 0) {
                Manager admin = new Manager();
                admin.setFullName("Головний Адміністратор");
                admin.setEmail("admin@agency.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole("ROLE_ADMIN");
                admin.setHiredate(LocalDate.now());
                managerRepo.save(admin);
                System.out.println(">>> Створено дефолтного адміністратора: admin@agency.com / admin123");
            }
        };
    }
}