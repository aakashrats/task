package com.aakash.task.ordersearch.runner;



import com.aakash.task.ordersearch.entity.Order;
import com.aakash.task.ordersearch.enums.OrderStatus;
import com.aakash.task.ordersearch.enums.PaymentMode;
import com.aakash.task.ordersearch.repository.OrderRepository;
import com.aakash.task.ordersearch.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

@Component
public class OrderRunner implements CommandLineRunner {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderService orderService;



    @Override
    public void run(String... args) {

        // Sample Data
        orderRepository.save(new Order(null,"Rahman", OrderStatus.DELIVERED,
                PaymentMode.COD,5500.0,LocalDate.of(2023,5,12)));

        orderRepository.save(new Order(null,"Ayesha",OrderStatus.PLACED,
                PaymentMode.UPI,3200.0,LocalDate.of(2024,1,10)));

        orderRepository.save(new Order(null,"Imran",OrderStatus.SHIPPED,
                PaymentMode.CARD,7200.0,LocalDate.of(2023,8,20)));

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========= ORDER SEARCH MENU =========");
            System.out.println("1. Find by Order Status");
            System.out.println("2. Find by Payment Mode");
            System.out.println("3. Find by Amount Greater Than");
            System.out.println("4. Find by Customer Name");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter Status (PLACED/SHIPPED/DELIVERED): ");
                    OrderStatus status =
                            OrderStatus.valueOf(sc.next().toUpperCase());
                    print(orderService.findByOrderStatus(status));
                }

                case 2 -> {
                    System.out.print("Enter Payment Mode (COD/UPI/CARD): ");
                    PaymentMode mode =
                            PaymentMode.valueOf(sc.next().toUpperCase());
                    print(orderService.findByPaymentMode(mode));
                }

                case 3 -> {
                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    print(orderService.findByTotalAmountGreaterThan(amount));
                }

                case 4 -> {
                    System.out.print("Enter Customer Name Keyword: ");
                    String keyword = sc.next();
                    print(orderService.findByCustomerNameContaining(keyword));
                }

                case 0 -> System.out.println("Exiting Order Search System...");

                default -> System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);
    }

    private void print(List<Order> orders) {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
        } else {
            orders.forEach(o ->
                    System.out.println("OrderId: " + o.getOrderId()
                            + ", Customer: " + o.getCustomerName()
                            + ", Amount: " + o.getTotalAmount()
                            + ", Status: " + o.getOrderStatus()
                            + ", Payment: " + o.getPaymentMode())
            );
        }
    }
}
