package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.Employee;
import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(Long id);

    Employee save(Employee employee);

    void delete(Long id);
}