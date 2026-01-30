package com.orgtechrepair.repair.repository;

import com.orgtechrepair.repair.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
