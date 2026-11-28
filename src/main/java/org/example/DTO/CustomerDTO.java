package org.example.DTO;

import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDTO {
    private String code;
    private String name;
    private String email;
    private String address;
}
