package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "managers")
@Data
public class Manager {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long managerid;

    @Column(name = "fullname", nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email; // Це буде наш логін

    @Column(nullable = false)
    private String password; // Додали пароль

    @Column(nullable = false)
    private String role; // Додали роль (наприклад, "ROLE_MANAGER" або "ROLE_ADMIN")

    private String phone;
    private LocalDate hiredate;
}