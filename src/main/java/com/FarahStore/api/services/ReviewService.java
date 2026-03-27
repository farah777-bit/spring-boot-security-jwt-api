package com.FarahStore.api.services;

import java.util.List;

import com.FarahStore.api.dto.ReviewRequestDto;
import com.FarahStore.api.dto.ReviewResponseDto;

public interface ReviewService {
   ReviewResponseDto addReview(ReviewRequestDto reviewRequestDto);

   List<ReviewResponseDto> getReviewsByProductId(Long productId);

   void deleteReview(Long reviewId);
}