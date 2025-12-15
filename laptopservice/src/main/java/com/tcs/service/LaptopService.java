package com.tcs.service;

import java.util.List;

import com.tcs.entity.Laptop;

public interface LaptopService {

    Laptop createLaptop(Laptop laptop);

    Laptop getLaptopById(Long id);

    List<Laptop> getAllLaptops();

    Laptop updateLaptop(Long id, Laptop laptop);

    void deleteLaptop(Long id);
}

