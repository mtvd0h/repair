package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.RepairDocumentPosition;
import java.util.List;

public interface RepairDocumentPositionService {

    List<RepairDocumentPosition> findAll();

    RepairDocumentPosition findById(Long id);

    RepairDocumentPosition save(RepairDocumentPosition position);

    void delete(Long id);
}