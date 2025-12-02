package com.ecommerce.Ecommerce_Project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartId;

    @OneToOne
    // what the following annotation does is to specify that the user_id column in the Cart table is a foreign key that references the primary key of the User table.
    // what will happen if we don't use this annotation is that JPA will create a default join column name based on the name of the associated entity and its primary key column.
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cart")
    private List<CartItem> cartItems = new ArrayList<>();

    private Double totalPrice= 0.0;
}
