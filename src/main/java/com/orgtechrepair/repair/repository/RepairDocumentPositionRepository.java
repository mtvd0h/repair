package com.orgtechrepair.repair.repository;

import com.orgtechrepair.repair.model.RepairDocumentPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RepairDocumentPositionRepository extends JpaRepository<RepairDocumentPosition, Long> {

    List<RepairDocumentPosition> findByDocumentId(Long documentId);
}