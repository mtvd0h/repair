package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.SparePartPrice;
import java.util.List;

public interface SparePartPriceService {

    List<SparePartPrice> findAll();

    SparePartPrice findById(Long id);

    SparePartPrice save(SparePartPrice price);

    void delete(Long id);
}