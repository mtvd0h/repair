package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.RepairType;
import com.orgtechrepair.repair.repository.RepairTypeRepository;
import com.orgtechrepair.repair.service.RepairTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RepairTypeServiceImpl implements RepairTypeService {

    private final RepairTypeRepository repository;

    @Override
    public List<RepairType> findAll() {
        return repository.findAll();
    }

    @Override
    public RepairType findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Тип ремонта не найден"));
    }

    @Override
    public RepairType save(RepairType repairType) {
        return repository.save(repairType);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}