package com.tcs.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tcs.dto.LaptopResponse;

@FeignClient(name = "laptop-service", url = "http://localhost:8001")
public interface LaptopClient {

    @GetMapping("/laptops/{id}")
    LaptopResponse getLaptopById(@PathVariable Long id);
}