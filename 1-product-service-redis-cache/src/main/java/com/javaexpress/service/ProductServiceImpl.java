package com.javaexpress.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.models.Product;
import com.javaexpress.repository.ProductRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository productRepository;
	
	@Override
	@CachePut(value="PRODUCT_CACHE",key="#result.id") // result = ProductResponseDto
	public ProductResponseDto addProduct(ProductRequestDto productRequestDto) {
		log.info("ProductServiceImpl addProduct {} ",productRequestDto.getName());
		Product product = new Product();
		BeanUtils.copyProperties(productRequestDto, product);
		
		Product dbProduct = productRepository.save(product);
		return mapToDto(dbProduct);
	}
	
	
	public ProductResponseDto mapToDto(Product product) {
		ProductResponseDto response = new ProductResponseDto();
		BeanUtils.copyProperties(product, response);
		return response;
	}

	@Override
	public boolean isProductExits(Long productId) {
		return productRepository.existsById(productId);
	}

	@Override
	@Cacheable(value="PRODUCT_CACHE",key="#productId") // 1L = ProductResponseDto
	public ProductResponseDto getProductById(Long productId) {
		return productRepository.findById(productId)
				.map(p -> mapToDto(p)) // ::
				.orElseThrow(() -> new RuntimeException("Product Not Found in DB"));
	}

    @CacheEvict(value="PRODUCT_CACHE", key= "#productId" )
	public void deleteProduct(Long productId) {
		productRepository.deleteById(productId);
	}


	@Override
	@Cacheable(value="productLists")
	public List<ProductResponseDto> getAllProducts() {
		return productRepository.findAll().stream().map(product -> mapToDto(product)).toList();
	}
    
    
}
