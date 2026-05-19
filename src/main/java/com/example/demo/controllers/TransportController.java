package com.example.demo.controllers;

import com.example.demo.entities.Transport;
import com.example.demo.repositories.TransportRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transports")
public class TransportController {

    private final TransportRepository transportRepository;

    public TransportController(TransportRepository transportRepository) {
        this.transportRepository = transportRepository;
    }

    @GetMapping
    public List<Transport> getAllTransports() {
        return transportRepository.findAll();
    }

    @PostMapping
    public Transport createTransport(@RequestBody Transport transport) {
        return transportRepository.save(transport);
    }

    @DeleteMapping("/{id}")
    public void deleteTransport(@PathVariable Long id) {
        transportRepository.deleteById(id);
    }
}