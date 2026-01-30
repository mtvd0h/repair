package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.Model;
import java.util.List;

public interface ModelService {
    List<Model> findAll();
    Model findById(Long id);
    Model save(Model model);
    void delete(Long id);
}