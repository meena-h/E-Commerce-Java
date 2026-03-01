package com.javaexpress.product.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.product.dto.ProductRequestDto;
import com.javaexpress.product.dto.ProductResponseDto;
import com.javaexpress.product.feign.ProductFeignClient;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	private ProductFeignClient productFeignClient;
	
	@PostMapping
	public ProductResponseDto addProduct(@RequestBody ProductRequestDto product) {
		return productFeignClient.addProduct(product);
	}
	
	
	@GetMapping("/{productId}")
	public ProductResponseDto getProduct(@PathVariable Long productId) {
		return productFeignClient.getProduct(productId);
	}
}
