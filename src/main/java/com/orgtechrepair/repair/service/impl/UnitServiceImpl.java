package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.Unit;
import com.orgtechrepair.repair.repository.UnitRepository;
import com.orgtechrepair.repair.service.UnitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UnitServiceImpl implements UnitService {

    private final UnitRepository repository;

    @Override
    public List<Unit> findAll() {
        return repository.findAll();
    }

    @Override
    public Unit findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Единица измерения не найдена"));
    }

    @Override
    public Unit save(Unit unit) {
        return repository.save(unit);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}