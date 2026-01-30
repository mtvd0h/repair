package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.RepairDocument;
import java.util.List;

public interface RepairDocumentService {

    List<RepairDocument> findAll();

    RepairDocument findById(Long id);

    RepairDocument save(RepairDocument document);

    void delete(Long id);
}