package com.tcs.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tcs.entity.Laptop;
import com.tcs.repository.LaptopRepository;

@Service
public class LaptopServiceImpl implements LaptopService {

    private final LaptopRepository laptopRepository;

    public LaptopServiceImpl(LaptopRepository laptopRepository) {
        this.laptopRepository = laptopRepository;
    }

    @Override
    public Laptop createLaptop(Laptop laptop) {
        return laptopRepository.save(laptop);
    }

    @Override
    public Laptop getLaptopById(Long id) {
        return laptopRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Laptop not found"));
    }

    @Override
    public List<Laptop> getAllLaptops() {
        return laptopRepository.findAll();
    }

    @Override
    public Laptop updateLaptop(Long id, Laptop laptop) {
        Laptop existingLaptop = laptopRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Laptop not found"));

        existingLaptop.setBrand(laptop.getBrand());
        existingLaptop.setModel(laptop.getModel());

        return laptopRepository.save(existingLaptop);
    }

    @Override
    public void deleteLaptop(Long id) {
        if (!laptopRepository.existsById(id)) {
            throw new RuntimeException("Laptop not found");
        }

        laptopRepository.deleteById(id);
    }
}

