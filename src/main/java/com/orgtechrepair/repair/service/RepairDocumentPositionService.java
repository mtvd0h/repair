package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.RepairDocumentPosition;
import java.util.List;

public interface RepairDocumentPositionService {

    List<RepairDocumentPosition> findAll();

    List<RepairDocumentPosition> findByDocumentId(Long documentId);

    RepairDocumentPosition findById(Long id);

    RepairDocumentPosition save(RepairDocumentPosition position);

    void delete(Long id);
}