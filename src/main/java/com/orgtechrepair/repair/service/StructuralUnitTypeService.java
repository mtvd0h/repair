package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.StructuralUnitType;
import java.util.List;

public interface StructuralUnitTypeService {

    List<StructuralUnitType> findAll();

    StructuralUnitType findById(Long id);

    StructuralUnitType save(StructuralUnitType type);

    void delete(Long id);
}