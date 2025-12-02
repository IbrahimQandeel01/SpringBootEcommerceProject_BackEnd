package com.ecommerce.Ecommerce_Project.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseAPI {
    private String message;
    private boolean state ;
}
