package org.example.DTO;


import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {

    private String orderNumber;
    private String orderDate;
    private String status;
    private String paymentOption;
    private int totalAmount;
    private String shippingAddress;
    private String customerName;
}
