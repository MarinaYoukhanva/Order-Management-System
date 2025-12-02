package org.example.persistence.dao;

import org.example.persistence.entity.Warehouse;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

public interface WarehouseDao {
    Warehouse save(Warehouse warehouse, Session session);

    Optional<Warehouse> findById(Long id, Session session);

    List<Warehouse> findAll(Session session);

    int delete(Long id, Session session);
}
