package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "clients")
@Data
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientid;

    @Column(name = "fullname", nullable = false)
    private String fullName;

    @Column(name = "passportnumber", nullable = false, unique = true)
    private String passportNumber;

    @Column(nullable = false)
    private String phone;

    private String email;
}