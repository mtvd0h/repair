package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.Model;
import com.orgtechrepair.repair.repository.ModelRepository;
import com.orgtechrepair.repair.service.ModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class    ModelServiceImpl implements ModelService {

    private final ModelRepository repository;

    @Override
    public List<Model> findAll() {
        return repository.findAll();
    }

    @Override
    public Model findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Модель не найдена"));
    }

    @Override
    public Model save(Model model) {
        return repository.save(model);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}