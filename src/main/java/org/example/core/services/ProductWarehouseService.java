package org.example.core.services;

import org.example.persistence.entity.ProductWarehouse;

import java.util.List;

public interface ProductWarehouseService {
    ProductWarehouse save(ProductWarehouse productWarehouse);

    ProductWarehouse update(ProductWarehouse productWarehouse);

    ProductWarehouse findById(Long id);

    List<ProductWarehouse> findAll();

    void deleteById(Long id);
}
