package com.tcs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tcs.entity.Laptop;

@Repository
public interface LaptopRepository extends JpaRepository<Laptop, Long> {
}

