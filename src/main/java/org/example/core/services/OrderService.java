package org.example.core.services;

import org.example.core.dto.SalesReportDto;
import org.example.persistence.entity.Order;
import org.example.persistence.entity.OrderItem;

import java.time.LocalDate;
import java.util.List;

public interface OrderService {
    Order placeOrder(Long customerId, List<OrderItem> orderItems);

    SalesReportDto salesReport(LocalDate fromDate, LocalDate toDate);

    List<Order> findAllOrdersByCustomerId(Long customerId);
}
