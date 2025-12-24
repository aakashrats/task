package com.aakash.task.ordersearch.service.impl;

import com.aakash.task.ordersearch.entity.Order;
import com.aakash.task.ordersearch.enums.OrderStatus;
import com.aakash.task.ordersearch.enums.PaymentMode;
import com.aakash.task.ordersearch.repository.OrderRepository;
import com.aakash.task.ordersearch.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public List<Order> findByOrderStatus(OrderStatus status) {
        return orderRepository.findByOrderStatus(status);
    }

    @Override
    public List<Order> findByPaymentMode(PaymentMode paymentMode) {
        return orderRepository.findByPaymentMode(paymentMode);
    }

    @Override
    public List<Order> findByTotalAmountGreaterThan(Double amount) {
        return orderRepository.findByTotalAmountGreaterThan(amount);
    }

    @Override
    public List<Order> findByOrderDateBetween(LocalDate start, LocalDate end) {
        return orderRepository.findByOrderDateBetween(start, end);
    }

    @Override
    public List<Order> findByCustomerNameContaining(String keyword) {
        return orderRepository.findByCustomerNameContaining(keyword);
    }
}
