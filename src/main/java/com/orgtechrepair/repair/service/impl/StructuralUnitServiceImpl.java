package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.StructuralUnit;
import com.orgtechrepair.repair.repository.StructuralUnitRepository;
import com.orgtechrepair.repair.service.StructuralUnitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StructuralUnitServiceImpl implements StructuralUnitService {

    private final StructuralUnitRepository repository;

    @Override
    public List<StructuralUnit> findAll() {
        return repository.findAll();
    }

    @Override
    public StructuralUnit findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Структурная единица не найдена"));
    }

    @Override
    public StructuralUnit save(StructuralUnit unit) {
        return repository.save(unit);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}