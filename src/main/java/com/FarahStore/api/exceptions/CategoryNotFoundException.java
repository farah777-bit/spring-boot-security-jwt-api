package com.FarahStore.api.exceptions;

	


public class CategoryNotFoundException extends RuntimeException{
	private static final long serialVerisionUID = 1 ;
	
	public CategoryNotFoundException(String message) {
		super(message);
	}
	
}
