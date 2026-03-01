package com.javaexpress.product.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.javaexpress.product.dto.ProductRequestDto;
import com.javaexpress.product.dto.ProductResponseDto;

@FeignClient(name="PRODUCT-SERVICE",path="/products")
public interface ProductFeignClient {

	@PostMapping
	public ProductResponseDto addProduct(@RequestBody ProductRequestDto product);
	
	@GetMapping("/{productId}")
	public ProductResponseDto getProduct(@PathVariable Long productId);
}
