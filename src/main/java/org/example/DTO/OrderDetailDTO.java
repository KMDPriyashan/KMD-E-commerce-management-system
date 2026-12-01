package org.example.DTO;


import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetailDTO {
    private String orderDetailCode;
    private String orderId;
    private String itemId;
    private String itemName;
    private int quantity;
    private double subTotal;
}
