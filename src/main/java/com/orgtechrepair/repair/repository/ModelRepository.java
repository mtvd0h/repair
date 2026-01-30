package com.orgtechrepair.repair.repository;

import com.orgtechrepair.repair.model.Model;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModelRepository extends JpaRepository<Model, Long> {
}
