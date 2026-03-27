package com.FarahStore.api.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.FarahStore.api.dto.ProductDto;
import com.FarahStore.api.dto.ProductResponse;
import com.FarahStore.api.exceptions.CategoryNotFoundException;
import com.FarahStore.api.exceptions.ProductNotFoundException;
import com.FarahStore.api.models.Category;
import com.FarahStore.api.models.Product;
import com.FarahStore.api.repository.CategoryRepository;
import com.FarahStore.api.repository.ProductRepository;
import com.FarahStore.api.services.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class ProductServiceImpl implements ProductService {
	private ProductRepository productRepository;
	private CategoryRepository categoryRepository;
	
	@Autowired
	public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
		super();
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}



	@Override
	public ProductDto createProduct(ProductDto productDto) {
		Product product = mapToEntity(productDto);
		
		Product newProduct = productRepository.save(product);
		
		ProductDto productResponse = mapToDto(newProduct);
		
		return productResponse;
	}


	@Override
	public ProductResponse getAllProducts(int pageNumber, int pageSize) {
		
		Pageable pageable =  PageRequest.of(pageNumber, pageSize);

		Page<Product> products = productRepository.findAll(pageable);
		List<Product> listOfProducts = products.getContent();
		List<ProductDto> content = listOfProducts.stream().map(p -> mapToDto(p)).collect(Collectors.toList());
		ProductResponse productResponse = new ProductResponse();
		productResponse.setContent(content);
		productResponse.setPageNumber(products.getNumber());
		productResponse.setPageSize(products.getSize());
		productResponse.setTotalElements(products.getTotalElements());
		productResponse.setTotalPages(products.getTotalPages());
		productResponse.setLast(products.isLast());
		
		return productResponse;
		
	}
	
	private ProductDto mapToDto(Product product) {
		ProductDto productDto = new ProductDto();
		
		productDto.setId(product.getId());
		productDto.setDescription(product.getDescription());
		productDto.setImage(product.getImage());
		productDto.setPrice(product.getPrice());
		productDto.setTitle(product.getTitle());
		productDto.setCategoryId(product.getCategory().getId());
		
		return productDto;
	}
	
	private Product mapToEntity (ProductDto productDto) {
		
		Product product = new Product();
		
		product.setDescription(productDto.getDescription());
		product.setImage(productDto.getImage());
		product.setPrice(productDto.getPrice());
		product.setTitle(productDto.getTitle());
		Category category = categoryRepository.findById(productDto.getCategoryId()).orElseThrow(()-> new CategoryNotFoundException("Category Not found"));
		product.setCategory(category);
		
		return product;
		
	}



	@Override
	public ProductDto getProductById(long id) {
		Product products = productRepository.findById(id).orElseThrow(()-> new ProductNotFoundException("The Product is not Found!"));
		return mapToDto(products);
	}



	@Override
	public ProductDto updateProduct(ProductDto productDto, long id) {
		Product product = productRepository.findById(id).orElseThrow(()-> new ProductNotFoundException("The Product is not Found!"));
		
		product.setDescription(productDto.getDescription());
		product.setImage(productDto.getImage());
		product.setPrice(productDto.getPrice());
		product.setTitle(productDto.getTitle());
		Category category = categoryRepository.findById(productDto.getCategoryId()).orElseThrow(()-> new CategoryNotFoundException("category not found"));
		product.setCategory(category);
		Product updatedProduct = productRepository.save(product);
		return mapToDto(updatedProduct);
		
	}



	@Override
	public void deleteProduct(long id) {
		Product product = productRepository.findById(id).orElseThrow(()-> new ProductNotFoundException("The Product is not Found!"));
		productRepository.delete(product);
		
	}



	@Override
	public List<ProductDto> getProductByCategoryId(long id) {
		List<Product> products = productRepository.findByCategoryId(id);
		return products.stream().map(product -> mapToDto(product)).collect(Collectors.toList());
	}
		

}































