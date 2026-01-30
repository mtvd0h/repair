package com.orgtechrepair.repair.repository;

import com.orgtechrepair.repair.model.RepairType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepairTypeRepository extends JpaRepository<RepairType, Long> {
}
