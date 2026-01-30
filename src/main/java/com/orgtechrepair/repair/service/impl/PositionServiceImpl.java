package com.orgtechrepair.repair.service.impl;

import com.orgtechrepair.repair.model.Position;
import com.orgtechrepair.repair.repository.PositionRepository;
import com.orgtechrepair.repair.service.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PositionServiceImpl implements PositionService {

    private final PositionRepository repository;

    @Override
    public List<Position> findAll() {
        return repository.findAll();
    }

    @Override
    public Position findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Должность не найдена"));
    }

    @Override
    public Position save(Position position) {
        return repository.save(position);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}