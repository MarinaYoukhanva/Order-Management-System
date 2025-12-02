package org.example.persistence.dao.impl;

import org.example.persistence.dao.WarehouseDao;
import org.example.persistence.entity.Warehouse;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

public class WarehouseDaoImpl implements WarehouseDao {

    @Override
    public Warehouse save(Warehouse warehouse, Session session) {
        session.persist(warehouse);
        return warehouse;
    }

    @Override
    public Optional<Warehouse> findById(Long id, Session session) {
        return session.byId(Warehouse.class).loadOptional(id);
    }

    @Override
    public List<Warehouse> findAll(Session session) {
        return session.createQuery("from Warehouse", Warehouse.class)
                .list();
    }

    @Override
    public int delete(Long id, Session session) {
        return session.createMutationQuery("delete from Warehouse w where w.id = :id")
                .setParameter("id", id)
                .executeUpdate();
    }
}
