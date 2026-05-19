package com.example.demo.services;

import com.example.demo.entities.Tour;
import com.example.demo.repositories.TourRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TourServiceTest {

    @Mock
    private TourRepository tourRepository;

    @InjectMocks
    private TourService tourService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllTours() {
        Tour tour = new Tour();
        tour.setName("Відпустка у Карпатах");
        tour.setPrice(new BigDecimal("5000.00"));

        when(tourRepository.findAll()).thenReturn(Collections.singletonList(tour));

        List<Tour> result = tourService.getAllTours();

        assertFalse(result.isEmpty());
        assertEquals("Відпустка у Карпатах", result.get(0).getName());

        verify(tourRepository, times(1)).findAll();
    }
}