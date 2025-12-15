package com.tcs.dto;

import com.tcs.entity.Employee;

public class LaptopResponse {

    private Long id;
    private String brand;
    private String model;
    
    // Added Employee Info
    private Employee employee;

    public LaptopResponse(Long id, String brand, String model) {
        this.id = id;
        this.brand = brand;
        this.model = model;
    }

    // Getter and Setter for Employee Info
    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    // Constructor, Getters, and Setters for LaptopResponse

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    // Employee-specific logic
    public void setEmployeeInfo(Employee employee) {
        this.employee = employee;
    }
}


