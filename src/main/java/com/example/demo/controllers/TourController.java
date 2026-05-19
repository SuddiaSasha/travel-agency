package com.example.demo.controllers;

import com.example.demo.entities.Tour;
import com.example.demo.services.TourService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Tours", description = "Tourism offers management")
@RestController
@RequestMapping("/api/tours")
public class TourController {

    private final TourService tourService;

    public TourController(TourService tourService) {
        this.tourService = tourService;
    }

    @Operation(summary = "Get list of all tours", description = "Returns all list of tours with info abt hotels and tranports")
    @GetMapping
    public List<Tour> getAllTours() {
        return tourService.getAllTours();
    }

    @PostMapping
    public Tour createTour(@RequestBody Tour tour) {
        return tourService.createTour(tour);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити тур")
    public void deleteTour(@PathVariable Long id) {
        tourService.deleteTour(id);
    }
}