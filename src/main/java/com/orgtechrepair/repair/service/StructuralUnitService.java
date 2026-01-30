package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.StructuralUnit;
import java.util.List;

public interface StructuralUnitService {

    List<StructuralUnit> findAll();

    StructuralUnit findById(Long id);

    StructuralUnit save(StructuralUnit unit);

    void delete(Long id);
}