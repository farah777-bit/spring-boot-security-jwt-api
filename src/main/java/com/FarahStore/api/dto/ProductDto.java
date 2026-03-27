package com.FarahStore.api.dto;

import lombok.Data;

@Data
public class ProductDto {
	private Long id;
	private String title ;
	private double price ;
	private String description;
	private long categoryId;
	private String image;
	
	

}
