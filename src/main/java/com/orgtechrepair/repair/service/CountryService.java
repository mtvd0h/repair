package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.Country;
import java.util.List;

public interface CountryService {
    List<Country> findAll();
    Country findById(Long id);
    Country save(Country country);
    void delete(Long id);
}