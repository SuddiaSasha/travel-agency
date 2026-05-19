package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tours")
@Data
public class Tour {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tourid;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal price;

    private LocalDate startdate;
    private LocalDate enddate;
    private String description;

    @ManyToOne
    @JoinColumn(name = "hotelid")
    private Hotel hotel;

    @ManyToOne
    @JoinColumn(name = "transportid")
    private Transport transport;
}