package com.FarahStore.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.FarahStore.api.models.Product;

public interface ProductRepository  extends JpaRepository<Product, Long>{
	List<Product> findByCategoryId(Long categoryId);
}
