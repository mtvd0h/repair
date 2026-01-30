package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.StructuralUnitType;
import com.orgtechrepair.repair.repository.StructuralUnitTypeRepository;
import com.orgtechrepair.repair.service.StructuralUnitTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StructuralUnitTypeServiceImpl implements StructuralUnitTypeService {

    private final StructuralUnitTypeRepository repository;

    @Override
    public List<StructuralUnitType> findAll() {
        return repository.findAll();
    }

    @Override
    public StructuralUnitType findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Тип структурной единицы не найден"));
    }

    @Override
    public StructuralUnitType save(StructuralUnitType type) {
        return repository.save(type);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}