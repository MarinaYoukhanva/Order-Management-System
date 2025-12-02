package org.example.core.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.core.services.ProductWarehouseService;
import org.example.persistence.dao.ProductWarehouseDao;
import org.example.persistence.entity.ProductWarehouse;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class ProductWarehouseServiceImpl implements ProductWarehouseService {

    private final ProductWarehouseDao productWarehouseDao;

    public ProductWarehouseServiceImpl(ProductWarehouseDao productWarehouseDao) {
        this.productWarehouseDao = productWarehouseDao;
    }

    @Override
    public ProductWarehouse save(ProductWarehouse productWarehouse) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            try {
                ProductWarehouse res = productWarehouseDao.save(productWarehouse, session);
                session.getTransaction().commit();
                return res;
            } catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }
        }
    }

    @Override
    public ProductWarehouse update(ProductWarehouse productWarehouse) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            productWarehouseDao.findById(productWarehouse.getId(), session)
                    .orElseThrow(() -> new EntityNotFoundException("ProductWarehouse not found"));
            try {
                ProductWarehouse res = productWarehouseDao.save(productWarehouse, session);
                session.getTransaction().commit();
                return res;
            } catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }
        }
    }

    @Override
    public ProductWarehouse findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return productWarehouseDao.findById(id, session)
                    .orElseThrow(() -> new EntityNotFoundException("ProductWarehouse not found"));
        }
    }

    @Override
    public List<ProductWarehouse> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return productWarehouseDao.findAll(session);
        }
    }

    @Override
    public void deleteById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            try {
                int affectedRows = productWarehouseDao.delete(id, session);
                if (affectedRows == 0)
                    throw new EntityNotFoundException("ProductWarehouse not found");
                session.getTransaction().commit();
            }catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }
        }
    }
}
