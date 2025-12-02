package org.example.core.services.impl;

import org.example.core.dto.SalesReportDto;
import org.example.core.services.OrderService;
import org.example.persistence.dao.*;
import org.example.persistence.entity.*;
import org.example.persistence.entity.enums.OrderStatus;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class OrderServiceImpl implements OrderService {

    private final OrderDao orderDao;
    private final CustomerDao customerDao;
    private final OrderItemDao orderItemDao;
    private final ProductDao productDao;
    private final ProductWarehouseDao productWarehouseDao;

    public OrderServiceImpl(
            OrderDao orderDao,
            CustomerDao customerDao,
            OrderItemDao orderItemDao,
            ProductDao productDao,
            ProductWarehouseDao productWarehouseDao) {
        this.orderDao = orderDao;
        this.customerDao = customerDao;
        this.orderItemDao = orderItemDao;
        this.productDao = productDao;
        this.productWarehouseDao = productWarehouseDao;
    }

    @Override
    public Order placeOrder(Long customerId, List<OrderItem> orderItems) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            try {
                Customer customer = customerDao.findById(customerId, session)
                        .orElseThrow(() -> new RuntimeException("Customer not found"));
                Order order = Order.builder()
                        .orderDate(LocalDateTime.now())
                        .status(OrderStatus.NEW)
                        .customer(customer)
                        .build();

                order = orderDao.save(order, session);
                for (OrderItem orderItem : orderItems) {
                    orderItem.setOrder(order);
//                    todo: fetch all products at once or pass ids or placeOrderDto to method
                    Product product = productDao.findById(
                            orderItem.getProduct().getId(), session).get();

                    List<ProductWarehouse> productWarehouses = productWarehouseDao
                            .findByProductId(product.getId(), session);
                    ProductWarehouse productWarehouse = productWarehouses
                            .stream().filter(pw -> pw.getWarehouse().getAddress().getCity()
                                    .equals(customer.getAddress().getCity()))
                            .toList().getFirst();
                    productWarehouse.setStockQuantity(
                            Math.max(0, productWarehouse.getStockQuantity() - orderItem.getQuantity())
                    );
                    order.setTotalPrice(
                            order.getTotalPrice() + product.getPrice()
                    );
                    productDao.save(product, session);
                    orderItemDao.save(orderItem, session);
                }
                orderDao.save(order, session);
                session.getTransaction().commit();
                return order;
            } catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }
        }
    }

    @Override
    public SalesReportDto salesReport(LocalDate fromDate, LocalDate toDate) {
        SalesReportDto salesReportDto;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            LocalDateTime start = fromDate.atStartOfDay();
            LocalDateTime end = toDate.plusDays(1).atStartOfDay();

            List<Order> orders = orderDao.findAllByDateRange(start, end, session);
            salesReportDto = SalesReportDto.builder()
                    .fromDate(start)
                    .toDate(end)
                    .totalOrders(orders.size())
                    .build();
            for (Order order : orders) {
                salesReportDto.setTotalPrice(salesReportDto.getTotalPrice() + order.getTotalPrice());
//                todo: query for retriever size of items
                salesReportDto.setTotalItems(salesReportDto.getTotalItems() + order.getOrderItems().size());
            }
        }
        return salesReportDto;
    }

    @Override
    public List<Order> findAllOrdersByCustomerId(Long customerId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return orderDao.findAllByCustomerId(customerId, session);
        }
    }
}
