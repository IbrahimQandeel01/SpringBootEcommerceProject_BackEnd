package com.ecommerce.Ecommerce_Project.service;

import com.ecommerce.Ecommerce_Project.exceptions.ResourceNotFoundException;
import com.ecommerce.Ecommerce_Project.model.Cart;
import com.ecommerce.Ecommerce_Project.model.Category;
import com.ecommerce.Ecommerce_Project.model.Product;
import com.ecommerce.Ecommerce_Project.payload.CartDTO;
import com.ecommerce.Ecommerce_Project.payload.ProductDTO;
import com.ecommerce.Ecommerce_Project.payload.ProductResponse;
import com.ecommerce.Ecommerce_Project.repository.CartRepo;
import com.ecommerce.Ecommerce_Project.repository.CategoryRepo;
import com.ecommerce.Ecommerce_Project.repository.ProductRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImp implements ProductService {
    @Autowired
    private CartRepo cartRepo;

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private FileService fileService;

    @Value("${project.image}")
    private String path ;

    @Override
    public ProductDTO createProduct(ProductDTO productDTO, Long categoryId) {
        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("there are no category with id :" + categoryId));
        Product product = modelMapper.map(productDTO, Product.class);
        product.setCategory(category);
        product.setImage("default.png");
        product.setSpecialPrice(product.getProductPrice() - (product.getProductPrice() * product.getDiscount()/100));
        productRepo.save(product);
        return modelMapper.map(product,ProductDTO.class);
    }


    @Override
    public ProductResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {

        Sort sortByAndDir = sortDir.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending():Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndDir);
        Page<Product> productPage = productRepo.findAll(pageDetails);
        List<Product> products = productPage.getContent();

        if(products.isEmpty()){
            throw new ResourceNotFoundException("No products found.");
        }

        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(products.stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .toList());
        productResponse.setPageNumber(productPage.getNumber());
        productResponse.setPageSize(productPage.getSize());
        productResponse.setTotalElements(productPage.getTotalElements());
        productResponse.setTotalPages(productPage.getTotalPages());
        productResponse.setLastPage(productPage.isLast());

        return productResponse;
    }

    @Override
    public ProductResponse getProductsByCategory(Integer pageNumber, Integer pageSize, String sortBy, String sortDir, Long categoryId) {

        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("there are no category with id :" + categoryId));

        Sort sortByAndDir = sortDir.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending():Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndDir);
        Page<Product> productPage = productRepo.findByCategory(pageDetails, category);
        List<Product> products = productPage.getContent();

        if(products.isEmpty()){
            throw new ResourceNotFoundException("No products found.");
        }

        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(products.stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .toList());
        productResponse.setPageNumber(productPage.getNumber());
        productResponse.setPageSize(productPage.getSize());
        productResponse.setTotalElements(productPage.getTotalElements());
        productResponse.setTotalPages(productPage.getTotalPages());
        productResponse.setLastPage(productPage.isLast());

        return productResponse;
    }

    @Override
    public ProductResponse getProductsByCKeyword(Integer pageNumber, Integer pageSize, String sortBy, String sortDir, String keyword) {
        Sort sortByAndDir = sortDir.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending():Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndDir);
        Page<Product> productPage = productRepo.findByProductNameLikeIgnoreCase(pageDetails,'%'+ keyword +'%');
        List<Product> products = productPage.getContent();

//        List<Product> products = productRepo.findByProductNameLikeIgnoreCase('%'+ keyword +'%');
        if(products.isEmpty()){
            throw new ResourceNotFoundException("No products found.");
        }

        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(products.stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .toList());
        productResponse.setPageNumber(productPage.getNumber());
        productResponse.setPageSize(productPage.getSize());
        productResponse.setTotalElements(productPage.getTotalElements());
        productResponse.setTotalPages(productPage.getTotalPages());
        productResponse.setLastPage(productPage.isLast());

        return productResponse;    }

    @Override
    public ProductDTO updateProduct(ProductDTO productDTO, Long productId) {
        Product unUpdatedProduct = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("there are no product with id :" + productId));

        Product newProduct = modelMapper.map(productDTO, Product.class);
        newProduct.setProductId(productId);
        newProduct.setCategory(unUpdatedProduct.getCategory());
        newProduct.setImage(unUpdatedProduct.getImage());
        newProduct.setSpecialPrice(newProduct.getProductPrice() - (newProduct.getProductPrice() * newProduct.getDiscount()/100));
        Product updatedProduct = productRepo.save(newProduct);
        return modelMapper.map(updatedProduct, ProductDTO.class);
    }

    @Override
    public void deleteProduct(Long productId) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("there are no category with id :" + productId));
        productRepo.delete(product);

        // DELETE
        List<Cart> carts = cartRepo.findCartsByProductId(productId);
        carts.forEach(cart -> cartService.deleteProductFromCart(cart.getCartId(), productId));

    }

    @Override
    public ProductDTO updateProductImage(Long productId, MultipartFile image) throws IOException {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("there are no product with id :" + productId));


        String fileName = fileService.uploadImage(image, path);
        product.setImage(fileName);
        Product updatedProduct = productRepo.save(product);

        List<Cart> carts = cartRepo.findCartsByProductId(productId);

        List<CartDTO> cartDTOs = carts.stream().map(cart -> {
            CartDTO cartDTO = modelMapper.map(cart, CartDTO.class);

            List<ProductDTO> products = cart.getCartItems().stream()
                    .map(p -> modelMapper.map(p.getProduct(), ProductDTO.class)).collect(Collectors.toList());

            cartDTO.setProducts(products);

            return cartDTO;

        }).collect(Collectors.toList());

        cartDTOs.forEach(cart -> cartService.updateProductInCarts(cart.getId(), productId));


        return modelMapper.map(updatedProduct, ProductDTO.class);


    }

}
