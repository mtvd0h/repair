package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.Unit;
import java.util.List;

public interface UnitService {

    List<Unit> findAll();

    Unit findById(Long id);

    Unit save(Unit unit);

    void delete(Long id);
}