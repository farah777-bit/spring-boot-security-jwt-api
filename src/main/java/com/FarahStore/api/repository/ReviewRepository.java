package com.FarahStore.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.FarahStore.api.models.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
	  List<Review> findByProductId(Long productId);
}
