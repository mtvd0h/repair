package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.OfficeEquipment;
import com.orgtechrepair.repair.repository.OfficeEquipmentRepository;
import com.orgtechrepair.repair.service.OfficeEquipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OfficeEquipmentServiceImpl implements OfficeEquipmentService {

    private final OfficeEquipmentRepository repository;

    @Override
    public List<OfficeEquipment> findAll() {
        return repository.findAll();
    }

    @Override
    public OfficeEquipment findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Оргтехника не найдена"));
    }

    @Override
    public OfficeEquipment save(OfficeEquipment equipment) {
        return repository.save(equipment);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}