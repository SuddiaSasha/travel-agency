package com.example.demo.controllers;

import com.example.demo.entities.Booking;
import com.example.demo.entities.Client;
import com.example.demo.services.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@Tag(name = "Бронювання", description = "Операції менеджера зі створення та перегляду броней")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    @Operation(summary = "Отримати всі бронювання")
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @PostMapping("/{tourId}")
    @Operation(summary = "Створити нову бронь для клієнта на конкретний тур")
    public Booking createBooking(@PathVariable Long tourId, @RequestBody Client client) {
        return bookingService.createBooking(tourId, client);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити бронювання")
    public void deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
    }
}