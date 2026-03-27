package com.FarahStore.api.services;

import java.util.List;

import com.FarahStore.api.dto.ProductDto;
import com.FarahStore.api.dto.ProductResponse;

public interface ProductService {
	
	ProductDto createProduct (ProductDto productDto);
	
	ProductResponse getAllProducts(int pageNumber, int pageSize);
	
	ProductDto getProductById (long id);
	
	ProductDto updateProduct(ProductDto productDto, long id);
	
	void deleteProduct (long id);
	
	List<ProductDto> getProductByCategoryId (long id);
}
