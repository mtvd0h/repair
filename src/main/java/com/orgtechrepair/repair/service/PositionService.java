package com.orgtechrepair.repair.service;

import com.orgtechrepair.repair.model.Position;
import java.util.List;

public interface PositionService {

    List<Position> findAll();

    Position findById(Long id);

    Position save(Position position);

    void delete(Long id);
}