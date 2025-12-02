package org.example.core.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.core.services.WarehouseService;
import org.example.persistence.dao.WarehouseDao;
import org.example.persistence.entity.Warehouse;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseDao warehouseDao;

    public WarehouseServiceImpl(WarehouseDao warehouseDao) {
        this.warehouseDao = warehouseDao;
    }

    @Override
    public Warehouse save(Warehouse warehouse) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            try {
                Warehouse res = warehouseDao.save(warehouse, session);
                session.getTransaction().commit();
                return res;
            } catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }
        }
    }

    @Override
    public Warehouse update(Warehouse warehouse) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            warehouseDao.findById(warehouse.getId(), session)
                    .orElseThrow(() -> new EntityNotFoundException("Warehouse not found"));
            try {
                Warehouse res = warehouseDao.save(warehouse, session);
                session.getTransaction().commit();
                return res;
            } catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }
        }
    }

    @Override
    public Warehouse findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return warehouseDao.findById(id, session)
                    .orElseThrow(() -> new EntityNotFoundException("Warehouse not found"));
        }
    }

    @Override
    public List<Warehouse> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return warehouseDao.findAll(session);
        }
    }

    @Override
    public void deleteById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            try {
                int affectedRows = warehouseDao.delete(id, session);
                if (affectedRows == 0)
                    throw new EntityNotFoundException("Warehouse not found");
                session.getTransaction().commit();
            }catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }
        }
    }
}
