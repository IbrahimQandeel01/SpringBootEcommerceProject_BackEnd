package com.ecommerce.Ecommerce_Project.conroller;

import com.ecommerce.Ecommerce_Project.config.AppConstant;
import com.ecommerce.Ecommerce_Project.payload.ProductDTO;
import com.ecommerce.Ecommerce_Project.payload.ProductResponse;
import com.ecommerce.Ecommerce_Project.payload.ResponseAPI;
import com.ecommerce.Ecommerce_Project.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("api/")
public class ProductController {
    @Autowired
    ProductService productService ;

    @PostMapping("/admin/categories/{categoryId}/product")
    public ResponseEntity<ProductDTO> createProduct(@PathVariable Long categoryId,@Valid @RequestBody ProductDTO productDTO) {
        ProductDTO savedProduct = productService.createProduct(productDTO, categoryId);
        return new ResponseEntity<ProductDTO>(savedProduct,HttpStatus.CREATED);
    }

//    @PostMapping("create/products/{categoryId}")
//    public ResponseEntity<List<CategoryDTO>> createProducts(@PathVariable Long categoryId, @Valid @RequestBody List<ProductDTO> productDTOs) {
//        for(ProductDTO productDTO : productDTOs){
//            productService.createProduct(productDTO, categoryId);
//        }
//        return new ResponseEntity<List<CategoryDTO>>(HttpStatus.CREATED);
//    }

    @GetMapping("/public/products")
    public ResponseEntity<ProductResponse> getAllProducts(@RequestParam(name = "pageNumber", defaultValue = AppConstant.PAGE_NUMBER, required = false) Integer pageNumber,
                                                          @RequestParam(name = "pageSize", defaultValue = AppConstant.PAGE_SIZE, required = false) Integer pageSize,
                                                          @RequestParam(name = "sortBy", defaultValue = AppConstant.PRODUCT_SORT_BY, required = false) String sortBy,
                                                          @RequestParam(name = "sortDir", defaultValue = AppConstant.SORT_DIR, required = false) String sortDir) {
        ProductResponse productResponse = productService.getAllProducts(pageNumber, pageSize, sortBy, sortDir);
        return new ResponseEntity<ProductResponse>(productResponse,HttpStatus.OK);
    }

    @GetMapping("/public/categories/{categoryId}/products")
    public ResponseEntity<ProductResponse> getProductsByCategory(@RequestParam(name = "pageNumber", defaultValue = AppConstant.PAGE_NUMBER, required = false) Integer pageNumber,
                                                                 @RequestParam(name = "pageSize", defaultValue = AppConstant.PAGE_SIZE, required = false) Integer pageSize,
                                                                 @RequestParam(name = "sortBy", defaultValue = AppConstant.PRODUCT_SORT_BY, required = false) String sortBy,
                                                                 @RequestParam(name = "sortDir", defaultValue = AppConstant.SORT_DIR, required = false) String sortDir,
                                                                 @PathVariable Long categoryId) {
        ProductResponse productResponse = productService.getProductsByCategory(pageNumber, pageSize, sortBy, sortDir, categoryId);
        return new ResponseEntity<ProductResponse>(productResponse,HttpStatus.OK);
    }
    @GetMapping("/public/products/keyword/{keyword}")
    public ResponseEntity<ProductResponse> getProductsByKeyword(@RequestParam(name = "pageNumber", defaultValue = AppConstant.PAGE_NUMBER, required = false) Integer pageNumber,
                                                                 @RequestParam(name = "pageSize", defaultValue = AppConstant.PAGE_SIZE, required = false) Integer pageSize,
                                                                 @RequestParam(name = "sortBy", defaultValue = AppConstant.PRODUCT_SORT_BY, required = false) String sortBy,
                                                                 @RequestParam(name = "sortDir", defaultValue = AppConstant.SORT_DIR, required = false) String sortDir,
                                                                 @PathVariable String keyword) {
        ProductResponse productResponse = productService.getProductsByCKeyword(pageNumber, pageSize, sortBy, sortDir, keyword);
        return new ResponseEntity<ProductResponse>(productResponse,HttpStatus.OK);
    }
    @PutMapping("/admin/products/{productId}")
    public ResponseEntity<ProductDTO> updateProduct(@Valid @RequestBody ProductDTO productDTO, @PathVariable Long productId){
        ProductDTO updatedProduct = productService.updateProduct(productDTO, productId);
        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
    }

    @DeleteMapping("/admin/products/{productId}")
    public ResponseEntity<ResponseAPI> deleteProduct(@PathVariable Long productId){
        productService.deleteProduct(productId);
        ResponseAPI responseAPI = new ResponseAPI();
        responseAPI.setMessage("Product with id "+productId+" deleted successfully.");
        responseAPI.setState(true);
        return new ResponseEntity<ResponseAPI>(responseAPI,HttpStatus.OK);
    }

    @PutMapping("/admin/products/{productId}/image" )
    public ResponseEntity<ProductDTO> updateProductImage(@PathVariable Long productId, MultipartFile image) throws IOException {
        ProductDTO updatedProduct = productService.updateProductImage(productId, image);
        return new ResponseEntity<ProductDTO>(updatedProduct, HttpStatus.OK);
    }
}

