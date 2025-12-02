package com.ecommerce.Ecommerce_Project.service;

import com.ecommerce.Ecommerce_Project.exceptions.APIException;
import com.ecommerce.Ecommerce_Project.exceptions.ResourceNotFoundException;
import com.ecommerce.Ecommerce_Project.model.Category;
import com.ecommerce.Ecommerce_Project.payload.CategoryDTO;
import com.ecommerce.Ecommerce_Project.payload.CategoryResponse;
import com.ecommerce.Ecommerce_Project.repository.CategoryRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImp implements CategoryService{


    @Autowired
    CategoryRepo categoryRepo;

    @Autowired
    ModelMapper modelMapper ;

    @Override
    public CategoryResponse getCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
        Sort sortByAndDir = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
//        Sort sortByAndDir ;
//        if (sortDir.equalsIgnoreCase("asc")){
//        sortByAndDir = Sort.by(sortBy).ascending(); }
//        else {
//        sortByAndDir = Sort.by(sortBy).descending(); }

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndDir);
        Page<Category> categoryPage = categoryRepo.findAll(pageDetails);
        List<Category> categories = categoryPage.getContent();
        if (categories.isEmpty()){
            throw new ResourceNotFoundException("No category created till now.");}
        List<CategoryDTO> content = categories.stream()
                .map(category -> modelMapper.map(category, CategoryDTO.class))
                .toList();
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setContent(content);

        categoryResponse.setPageNumber(pageNumber);
        categoryResponse.setPageSize(pageSize);
        categoryResponse.setTotalElements(categoryPage.getTotalElements());
        categoryResponse.setTotalPages(categoryPage.getTotalPages());
        categoryResponse.setLastPage(categoryPage.isLast());

        return categoryResponse;
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category = modelMapper.map(categoryDTO, Category.class);
        Category categoryInDB = categoryRepo.findByCategoryName(category.getCategoryName());
        if (categoryInDB != null)
            throw new APIException("Category with the name " + category.getCategoryName() + " already exists !!!");
        Category savedCategory = categoryRepo.save(category);
        return modelMapper.map(savedCategory, CategoryDTO.class);
    }

    @Override
    public CategoryDTO deleteCategory(long categoryId) {
        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("the category with %d Id is not found ",categoryId)));
        categoryRepo.delete(category);
        return modelMapper.map(category, CategoryDTO.class);
    }

    @Override
    public CategoryDTO updateCategory(CategoryDTO categoryDTO, long categoryId) {

        Category existingCategory = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("the category %d id isn't exist :",categoryId)));

        Category category = modelMapper.map(categoryDTO,Category.class);
        category.setCategoryId(categoryId);
        Category updatedCategory = categoryRepo.save(category);

        return modelMapper.map(updatedCategory, CategoryDTO.class);
    }



}
