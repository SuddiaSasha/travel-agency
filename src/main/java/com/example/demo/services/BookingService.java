package com.example.demo.services;

import com.example.demo.entities.Booking;
import com.example.demo.entities.Client;
import com.example.demo.entities.Tour;
import com.example.demo.repositories.BookingRepository;
import com.example.demo.repositories.ClientRepository;
import com.example.demo.repositories.TourRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ClientRepository clientRepository;
    private final TourRepository tourRepository;

    public BookingService(BookingRepository bookingRepository, ClientRepository clientRepository, TourRepository tourRepository) {
        this.bookingRepository = bookingRepository;
        this.clientRepository = clientRepository;
        this.tourRepository = tourRepository;
    }

    @Transactional
    public Booking createBooking(Long tourId, Client clientData) {
        Client savedClient = clientRepository.save(clientData);

        Tour tour = tourRepository.findById(tourId)
                .orElseThrow(() -> new RuntimeException("Тур з ID " + tourId + " не знайдено"));

        Booking booking = new Booking();
        booking.setClient(savedClient);
        booking.setTour(tour);
        booking.setBookingdate(LocalDate.now());
        booking.setStatus("НОВЕ");

        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Transactional
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}