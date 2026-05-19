package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hotels")
@Data
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hotelid;

    @Column(nullable = false)
    private String name;

    private int stars;
    private String address;

    @ManyToOne
    @JoinColumn(name = "countryid", nullable = false)
    private Country country;
}