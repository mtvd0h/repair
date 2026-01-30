package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.RepairDocument;
import com.orgtechrepair.repair.repository.RepairDocumentRepository;
import com.orgtechrepair.repair.service.RepairDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RepairDocumentServiceImpl implements RepairDocumentService {

    private final RepairDocumentRepository repository;

    @Override
    public List<RepairDocument> findAll() {
        return repository.findAll();
    }

    @Override
    public RepairDocument findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Документ о ремонте не найден"));
    }

    @Override
    public RepairDocument save(RepairDocument document) {
        return repository.save(document);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}