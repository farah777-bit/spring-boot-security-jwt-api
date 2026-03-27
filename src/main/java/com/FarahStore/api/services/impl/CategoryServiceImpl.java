package com.FarahStore.api.services.impl;




import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.FarahStore.api.dto.CategoryRequestDto;
import com.FarahStore.api.dto.CategoryResponseDto;
import com.FarahStore.api.exceptions.CategoryNotFoundException;
import com.FarahStore.api.models.Category;
import com.FarahStore.api.repository.CategoryRepository;
import com.FarahStore.api.services.CategoryService;

	@Service
	public class CategoryServiceImpl implements CategoryService {

	    private final CategoryRepository categoryRepository;

	    public CategoryServiceImpl(CategoryRepository categoryRepository) {
	        this.categoryRepository = categoryRepository;
	    }

	    @Override
	    public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto) {
	        Category category = new Category();
	        category.setName(categoryRequestDto.getName());

	        Category savedCategory = categoryRepository.save(category);

	        return mapToDto(savedCategory);
	    }

	    @Override
	    public List<CategoryResponseDto> getAllCategories() {
	        List<Category> categories = categoryRepository.findAll();

	        return categories.stream()
	                .map(this::mapToDto)
	                .collect(Collectors.toList());
	    }

	    @Override
	    public CategoryResponseDto getCategoryById(Long id) {
	        Category category = categoryRepository.findById(id)
	                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));

	        return mapToDto(category);
	    }

	    @Override
	    public CategoryResponseDto updateCategory(Long id, CategoryRequestDto categoryRequestDto) {
	        Category category = categoryRepository.findById(id)
	                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));

	        category.setName(categoryRequestDto.getName());

	        Category updatedCategory = categoryRepository.save(category);

	        return mapToDto(updatedCategory);
	    }

	    @Override
	    public void deleteCategory(Long id) {
	        Category category = categoryRepository.findById(id)
	                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));

	        categoryRepository.delete(category);
	    }

	    private CategoryResponseDto mapToDto(Category category) {
	        CategoryResponseDto dto = new CategoryResponseDto();
	        dto.setId(category.getId());
	        dto.setName(category.getName());
	        return dto;
	    }
	}