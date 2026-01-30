package com.orgtechrepair.repair.repository;

import com.orgtechrepair.repair.model.SparePart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SparePartRepository extends JpaRepository<SparePart, Long> {
}
