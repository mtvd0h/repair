package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.SparePart;
import com.orgtechrepair.repair.repository.SparePartRepository;
import com.orgtechrepair.repair.service.SparePartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SparePartServiceImpl implements SparePartService {

    private final SparePartRepository repository;

    @Override
    public List<SparePart> findAll() {
        return repository.findAll();
    }

    @Override
    public SparePart findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Запчасть не найдена"));
    }

    @Override
    public SparePart save(SparePart sparePart) {
        return repository.save(sparePart);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}