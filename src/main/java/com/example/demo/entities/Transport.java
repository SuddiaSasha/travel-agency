package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "transports")
@Data
public class Transport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transportid;

    @Column(nullable = false)
    private String type;

    @Column(name = "carriername", nullable = false)
    private String carrierName;
}