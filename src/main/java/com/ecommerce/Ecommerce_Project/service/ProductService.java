package com.ecommerce.Ecommerce_Project.service;

import com.ecommerce.Ecommerce_Project.payload.ProductDTO;
import com.ecommerce.Ecommerce_Project.payload.ProductResponse;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ProductService {

    

    ProductResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortDir) ;
    ProductDTO createProduct(@Valid ProductDTO productDTO, Long categoryId);

    ProductResponse getProductsByCategory(Integer pageNumber, Integer pageSize, String sortBy, String sortDir, Long categoryId);

    ProductResponse getProductsByCKeyword(Integer pageNumber, Integer pageSize, String sortBy, String sortDir, String keyword);

    ProductDTO updateProduct(@Valid ProductDTO productDTO, Long productId);

    void deleteProduct(Long productId);

    ProductDTO updateProductImage(Long productId, MultipartFile image) throws IOException;
}
