package com.FarahStore.api.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.FarahStore.api.dto.ProductDto;
import com.FarahStore.api.dto.ProductResponse;
import com.FarahStore.api.models.Product;
import com.FarahStore.api.services.ProductService;

@RestController
@RequestMapping("/api/")
public class ProductController {
	
	private ProductService productsService;
	
	
	@Autowired
	public ProductController(ProductService productsService) {
		super();
		this.productsService = productsService;
	}

	@GetMapping("products")
	public ResponseEntity<ProductResponse> getProducts(
			@RequestParam(value = "pageNumber", defaultValue = "0", required = false) int pageNumber,
			@RequestParam(value = "pageSize", defaultValue = "2", required = false) int pageSize
			){
		return new ResponseEntity<> (productsService.getAllProducts(pageNumber,pageSize),HttpStatus.OK);
	}

	@GetMapping("products/{id}")
	public ResponseEntity<ProductDto> getProductDetails (@PathVariable long id) {
		return new ResponseEntity<>(productsService.getProductById(id),HttpStatus.OK);
	}
	
	@PostMapping("products/create")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<ProductDto> createProduct (@RequestBody ProductDto productDto){
		return new ResponseEntity<>(productsService.createProduct(productDto),HttpStatus.CREATED);
	}
	
	@PutMapping("products/{id}/update")
	public ResponseEntity<ProductDto> updateProduct (@RequestBody ProductDto productDto, @PathVariable("id") long id){
		ProductDto response = productsService.updateProduct(productDto, id);
		return new ResponseEntity<> (response, HttpStatus.OK);
	}
	
	@DeleteMapping("products/{id}/delete")
	public ResponseEntity<String> deleteProduct (@PathVariable("id") long id){
		productsService.deleteProduct(id);
		return new  ResponseEntity<>("Deleted Successfuly",HttpStatus.OK);
	}
	
	@GetMapping("/products/category/{categoryId}")
	public List<ProductDto> getProductByCategoryId(@PathVariable(value="categoryId") long categoryId){
		return productsService.getProductByCategoryId(categoryId);
	}
	
	
}
