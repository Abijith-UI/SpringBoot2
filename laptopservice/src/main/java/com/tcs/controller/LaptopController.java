package com.tcs.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.entity.Laptop;
import com.tcs.service.LaptopService;

@RestController
@RequestMapping("/laptops")
public class LaptopController {

    private final LaptopService laptopService;

    public LaptopController(LaptopService laptopService) {
        this.laptopService = laptopService;
    }

    // Create Laptop
    @PostMapping
    public Laptop create(@RequestBody Laptop laptop) {
        return laptopService.createLaptop(laptop);
    }

    // Get Laptop by ID
    @GetMapping("/{id}")
    public Laptop getById(@PathVariable Long id) {
        return laptopService.getLaptopById(id);
    }

    // Get All Laptops
    @GetMapping
    public List<Laptop> getAll() {
        return laptopService.getAllLaptops();
    }

    // Update Laptop by ID
    @PutMapping("/{id}")
    public Laptop update(@PathVariable Long id, @RequestBody Laptop laptop) {
        return laptopService.updateLaptop(id, laptop);
    }

    // Delete Laptop by ID
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        laptopService.deleteLaptop(id);
    }
}

