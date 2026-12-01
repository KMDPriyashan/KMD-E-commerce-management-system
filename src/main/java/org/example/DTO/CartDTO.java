package org.example.DTO;


import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CartDTO {
    private String cartItemCode;
    private String customerId;
    private String itemId;
    private String itemName;
    private int quantity;
    private Double price;

}
