package com.FarahStore.api.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FarahStore.api.dto.ReviewRequestDto;
import com.FarahStore.api.dto.ReviewResponseDto;
import com.FarahStore.api.exceptions.ProductNotFoundException;
import com.FarahStore.api.exceptions.ReviewNotFoundException;
import com.FarahStore.api.models.Product;
import com.FarahStore.api.models.Review;
import com.FarahStore.api.repository.ProductRepository;
import com.FarahStore.api.repository.ReviewRepository;
import com.FarahStore.api.services.ReviewService;


@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    @Autowired
    public ReviewServiceImpl(ReviewRepository reviewRepository, ProductRepository productRepository) {
        this.reviewRepository = reviewRepository;
        this.productRepository = productRepository;
    }

    @Override
    public ReviewResponseDto addReview(ReviewRequestDto reviewRequestDto) {
        Product product = productRepository.findById(reviewRequestDto.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        Review review = new Review();
        review.setTitle(reviewRequestDto.getTitle());
        review.setContent(reviewRequestDto.getContent());
        review.setRating(reviewRequestDto.getRating());
        review.setProduct(product);

        Review savedReview = reviewRepository.save(review);

        return mapToDto(savedReview);
    }

    @Override
    public List<ReviewResponseDto> getReviewsByProductId(Long productId) {
        List<Review> reviews = reviewRepository.findByProductId(productId);

        return reviews.stream().map(review -> mapToDto(review))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteReview(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ReviewNotFoundException("Review not found"));

        reviewRepository.delete(review);
    }

    private ReviewResponseDto mapToDto(Review review) {
        ReviewResponseDto dto = new ReviewResponseDto();
        dto.setId(review.getId());
        dto.setTitle(review.getTitle());
        dto.setContent(review.getContent());
        dto.setRating(review.getRating());
        dto.setProductId(review.getProduct().getId());
        dto.setProductTitle(review.getProduct().getTitle());
        return dto;
    }
}