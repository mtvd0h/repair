package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.SparePartPrice;
import com.orgtechrepair.repair.repository.SparePartPriceRepository;
import com.orgtechrepair.repair.service.SparePartPriceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SparePartPriceServiceImpl implements SparePartPriceService {

    private final SparePartPriceRepository repository;

    @Override
    public List<SparePartPrice> findAll() {
        return repository.findAll();
    }

    @Override
    public SparePartPrice findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Цена запчасти не найдена"));
    }

    @Override
    public SparePartPrice save(SparePartPrice price) {
        return repository.save(price);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}