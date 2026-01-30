package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.Country;
import com.orgtechrepair.repair.repository.CountryRepository;
import com.orgtechrepair.repair.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final CountryRepository repository;

    @Override
    public List<Country> findAll() {
        return repository.findAll();
    }

    @Override
    public Country findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Страна не найдена"));
    }

    @Override
    public Country save(Country country) {
        return repository.save(country);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}