package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.SparePart;
import java.util.List;

public interface SparePartService {
    List<SparePart> findAll();
    SparePart findById(Long id);
    SparePart save(SparePart sparePart);
    void delete(Long id);
}