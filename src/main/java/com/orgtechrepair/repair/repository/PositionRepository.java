package com.orgtechrepair.repair.repository;

import com.orgtechrepair.repair.model.Position;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PositionRepository extends JpaRepository<Position, Long> {
}
