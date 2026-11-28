package org.example.DTO;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ItemDTO {

    private String code;
    private String name;
    private String description;
    private Double price;
    private int discount;
}
