package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingid;

    private LocalDate bookingdate;
    private String status;

    @ManyToOne
    @JoinColumn(name = "clientid", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "tourid", nullable = false)
    private Tour tour;

    @ManyToOne
    @JoinColumn(name = "managerid")
    private Manager manager;
}