package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.RepairDocumentPosition;
import com.orgtechrepair.repair.repository.RepairDocumentPositionRepository;
import com.orgtechrepair.repair.service.RepairDocumentPositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RepairDocumentPositionServiceImpl implements RepairDocumentPositionService {

    private final RepairDocumentPositionRepository repository;

    @Override
    public List<RepairDocumentPosition> findAll() {
        return repository.findAll();
    }

    @Override
    public List<RepairDocumentPosition> findByDocumentId(Long documentId) {
        return repository.findByDocumentId(documentId);
    }

    @Override
    public RepairDocumentPosition findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public RepairDocumentPosition save(RepairDocumentPosition position) {
        return repository.save(position);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}