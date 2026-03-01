package com.javaexpress.service;

import java.util.List;

import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;

public interface ProductService {

	ProductResponseDto addProduct(ProductRequestDto productRequestDto);
	
	boolean isProductExits(Long productId);
	
	ProductResponseDto getProductById(Long productId);
	
	public void deleteProduct(Long id);
	
	List<ProductResponseDto> getAllProducts();
}
