package org.example.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "order")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String orderNumber;
    private String orderDate;
    private String status;
    private String paymentOption;
    private int totalAmount;
    private String shippingAddress;
    private String customerName;
}
