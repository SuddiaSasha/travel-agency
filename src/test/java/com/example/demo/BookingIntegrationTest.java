package com.example.demo;

import com.example.demo.entities.Country;
import com.example.demo.entities.Hotel;
import com.example.demo.entities.Tour;
import com.example.demo.repositories.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.TimeZone;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
public class BookingIntegrationTest {

    static {
        System.setProperty("user.timezone", "UTC");
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private TourRepository tourRepository;
    @Autowired
    private HotelRepository hotelRepository;
    @Autowired
    private CountryRepository countryRepository;

    private Long testTourId;

    @BeforeEach
    void setUp() {
        bookingRepository.deleteAll();
        tourRepository.deleteAll();
        hotelRepository.deleteAll();
        countryRepository.deleteAll();

        Country c = new Country();
        c.setName("Україна");
        c.setVisaRequired(false);
        c = countryRepository.save(c);

        Hotel h = new Hotel();
        h.setName("Тестовий Готель");
        h.setStars(5);
        h.setCountry(c);
        h = hotelRepository.save(h);

        Tour t = new Tour();
        t.setName("Тестовий Тур");
        t.setPrice(BigDecimal.valueOf(1000));
        t.setStartdate(LocalDate.now());
        t.setEnddate(LocalDate.now().plusDays(7));
        t.setHotel(h);
        t = tourRepository.save(t);

        this.testTourId = t.getTourid();
    }

    @Test
    @WithMockUser(roles = "MANAGER")
    public void managerCanCreateBooking() throws Exception {
        String clientJson = "{\"fullName\": \"Тест Тестович\", \"phone\": \"000\", \"email\": \"test@test.com\", \"passportNumber\": \"XX000\"}";

        mockMvc.perform(post("/api/bookings/" + testTourId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(clientJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("НОВЕ"));
    }

    @Test
    @WithMockUser(roles = "MANAGER")
    public void managerCanGetAllBookings() throws Exception {
        mockMvc.perform(get("/api/bookings"))
                .andExpect(status().isOk());
    }

    @Test
    public void anonymousCannotAccessBookings() throws Exception {
        mockMvc.perform(get("/api/bookings"))
                .andExpect(status().isUnauthorized());
    }
}