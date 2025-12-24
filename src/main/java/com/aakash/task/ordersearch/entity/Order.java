package com.aakash.task.ordersearch.entity;

import com.aakash.task.ordersearch.enums.OrderStatus;
import com.aakash.task.ordersearch.enums.PaymentMode;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private String customerName;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;

    private Double totalAmount;
    private LocalDate orderDate;
}
