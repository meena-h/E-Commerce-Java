package com.javaexpress.service;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.model.Product;
import com.javaexpress.repository.ProductRepository;

@Service
public class ProductItemWriter implements ItemWriter<Product>{

	@Autowired
	private ProductRepository productRepository;
	
	@Override
	public void write(Chunk<? extends Product> products) throws Exception {
		productRepository.saveAll(products);
	}

	
	
}
