package com.tcs.service;

import com.tcs.dto.LaptopResponse;
import com.tcs.entity.Employee;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    Employee assignLaptop(Long employeeId, Long laptopId);

    Employee getEmployeeById(Long id);

    LaptopResponse getEmployeeWithLaptop(Long id);

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);
}

