package com.aakash.task.ordersearch.service;

import com.aakash.task.ordersearch.entity.Order;
import com.aakash.task.ordersearch.enums.OrderStatus;
import com.aakash.task.ordersearch.enums.PaymentMode;

import java.time.LocalDate;
import java.util.List;

public interface OrderService {

    List<Order> findByOrderStatus(OrderStatus status);

    List<Order> findByPaymentMode(PaymentMode paymentMode);

    List<Order> findByTotalAmountGreaterThan(Double amount);

    List<Order> findByOrderDateBetween(LocalDate start, LocalDate end);

    List<Order> findByCustomerNameContaining(String keyword);
}
