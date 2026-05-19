package com.example.demo.controllers;

import com.example.demo.entities.Manager;
import com.example.demo.repositories.ManagerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/managers")
public class ManagerController {
    private final ManagerRepository managerRepository;
    private final PasswordEncoder passwordEncoder;

    public ManagerController(ManagerRepository managerRepository, PasswordEncoder passwordEncoder) {
        this.managerRepository = managerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public List<Manager> getAllManagers() {
        return managerRepository.findAll();
    }

    @PostMapping
    public Manager createManager(@RequestBody Manager manager) {
        manager.setPassword(passwordEncoder.encode(manager.getPassword()));
        if (manager.getHiredate() == null) {
            manager.setHiredate(LocalDate.now());
        }
        return managerRepository.save(manager);
    }

    @DeleteMapping("/{id}")
    public void deleteManager(@PathVariable Long id) {
        managerRepository.deleteById(id);
    }
}