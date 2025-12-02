package com.ecommerce.Ecommerce_Project.conroller;

import com.ecommerce.Ecommerce_Project.config.AppConstant;
import com.ecommerce.Ecommerce_Project.payload.CategoryDTO;
import com.ecommerce.Ecommerce_Project.payload.CategoryResponse;
import com.ecommerce.Ecommerce_Project.service.CategoryService;
import com.ecommerce.Ecommerce_Project.service.CategoryServiceImp;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/")
public class CategoryController {

    CategoryService categoryService;
    public CategoryController(CategoryServiceImp categoryService){
        this.categoryService = categoryService;
    }

    @GetMapping("public/categories")
    public ResponseEntity<CategoryResponse> getCategories(@RequestParam(name = "pageNumber", defaultValue = AppConstant.PAGE_NUMBER, required = false) Integer pageNumber,
                                                          @RequestParam(name = "pageSize", defaultValue = AppConstant.PAGE_SIZE, required = false) Integer pageSize,
                                                          @RequestParam(name = "sortBy", defaultValue = AppConstant.SORT_BY, required = false) String sortBy,
                                                          @RequestParam(name = "sortDir", defaultValue = AppConstant.SORT_DIR, required = false) String sortDir){
            CategoryResponse categories = categoryService.getCategories(pageNumber,pageSize,sortBy,sortDir);
            return new ResponseEntity<>(categories, HttpStatus.OK);

    }

    @PostMapping("admin/categories")
    public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTO)  {
        CategoryDTO savedCategory = categoryService.createCategory(categoryDTO);
        return new ResponseEntity<CategoryDTO>(savedCategory, HttpStatus.CREATED);
    }

    @DeleteMapping("admin/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable int categoryId){
            CategoryDTO deletedCategory = categoryService.deleteCategory(categoryId);
            return new ResponseEntity<>(deletedCategory, HttpStatus.OK) ;
    }

    @PutMapping("admin/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> updateCategory(@Valid @RequestBody CategoryDTO categoryDTO, @PathVariable long categoryId){
        CategoryDTO newCategory = categoryService.updateCategory(categoryDTO, categoryId);
        return new ResponseEntity<>(newCategory, HttpStatus.CREATED);
    }
}
