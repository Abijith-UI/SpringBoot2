package com.tcs.service;

import org.springframework.stereotype.Service;

import com.tcs.client.LaptopClient;
import com.tcs.dto.LaptopResponse;
import com.tcs.entity.Employee;
import com.tcs.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final LaptopClient laptopClient;

    public EmployeeServiceImpl(EmployeeRepository repository, LaptopClient laptopClient) {
        this.repository = repository;
        this.laptopClient = laptopClient;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        employee.setLaptopId(null); // Initially no laptop assigned
        return repository.save(employee);
    }

    @Override
    public Employee assignLaptop(Long employeeId, Long laptopId) {
        // Find the employee by ID
        Employee emp = repository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // Assign the laptop ID to the employee
        emp.setLaptopId(laptopId);

        // Save and return the updated employee
        return repository.save(emp);
    }


    @Override
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @Override
    public LaptopResponse getEmployeeWithLaptop(Long id) {
        Employee emp = getEmployeeById(id);

        // Fetch laptop details only if laptopId is assigned
        LaptopResponse laptop = null;
        if (emp.getLaptopId() != null) {
            laptop = laptopClient.getLaptopById(emp.getLaptopId());
        }

        // Set employee information inside the laptop response
        if (laptop != null) {
            laptop.setEmployeeInfo(emp);
        }

        return laptop;  // Returning LaptopResponse with Employee info inside
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existing = getEmployeeById(id);
        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        return repository.save(existing);
    }

    @Override
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}


