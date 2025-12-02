package com.ecommerce.Ecommerce_Project.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponse {
    private List<CategoryDTO> content;
    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElements;
    private Integer totalPages;
    private Boolean lastPage;
    // question : why here we used Integer not int?
    // answer : because Integer can be null but int cannot be null
    // so when we will create the object of this class without setting these values they will be null
    // this is useful in some cases like when we want to send the response without pagination details
}
