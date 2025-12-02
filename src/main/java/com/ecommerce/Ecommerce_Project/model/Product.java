package com.ecommerce.Ecommerce_Project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    @Size(min = 3, message = "Product name must be at least 3 characters long")
    private String productName;
    private String image ;
    @Size(min = 6, message = "Product name must be at least 6 characters long")
    private String productDescription;
    private Integer quantity;
    private double specialPrice;
    private double productPrice;
    private double discount;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "seller_id")
    private User seller;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<CartItem> products = new ArrayList<>();
}
