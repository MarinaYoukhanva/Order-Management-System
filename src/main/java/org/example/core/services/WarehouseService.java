package org.example.core.services;

import org.example.persistence.entity.Warehouse;

import java.util.List;

public interface WarehouseService {
    Warehouse save(Warehouse warehouse);

    Warehouse update(Warehouse warehouse);

    Warehouse findById(Long id);

    List<Warehouse> findAll();

    void deleteById(Long id);
}
