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
    public RepairDocumentPosition findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Позиция документа не найдена"));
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