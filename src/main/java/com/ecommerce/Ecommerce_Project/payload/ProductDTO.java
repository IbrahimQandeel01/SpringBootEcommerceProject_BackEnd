package com.ecommerce.Ecommerce_Project.payload;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    // @NotNull means the value cannot be null, but it can be empty (for strings).
    // @NotBlank means the value cannot be null and must contain at least one non-whitespace character.
    @Size(min = 3, message = "Product name must be at least 3 characters long")
    private String productName;
    private String image ;
    @Size(min = 6, message = "Product name must be at least 6 characters long")
    private String productDescription;
    private Integer quantity;
    private double specialPrice;
    private double productPrice;
    private double discount;

//    @ManyToOne
//    private User sellerId

}
