package com.FarahStore.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReviewResponseDto {
	private Long id;
    private String title;
    private String content;
    private int rating;
    private Long productId;
    private String productTitle;
}
