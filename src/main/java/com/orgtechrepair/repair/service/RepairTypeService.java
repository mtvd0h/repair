package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.RepairType;
import java.util.List;

public interface RepairTypeService {
    List<RepairType> findAll();
    RepairType findById(Long id);
    RepairType save(RepairType repairType);
    void delete(Long id);
}
