package com.ecommerce.Ecommerce_Project.payload;

import com.ecommerce.Ecommerce_Project.model.Cart;
import com.ecommerce.Ecommerce_Project.model.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CartItemDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Cart cart;
    private Product product;
    private Integer quantity;
    private Double discount;
    private Double productPrice;
}
