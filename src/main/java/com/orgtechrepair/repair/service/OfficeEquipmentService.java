package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.OfficeEquipment;
import java.util.List;

public interface OfficeEquipmentService {

    List<OfficeEquipment> findAll();

    OfficeEquipment findById(Long id);

    OfficeEquipment save(OfficeEquipment equipment);

    void delete(Long id);
}