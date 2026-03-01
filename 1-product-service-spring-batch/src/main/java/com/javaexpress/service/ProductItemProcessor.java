package com.javaexpress.service;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Service;

import com.javaexpress.model.Product;

@Service
public class ProductItemProcessor implements ItemProcessor<Product, Product>{

	@Override
	public Product process(Product item) throws Exception {
		item.setName(item.getName().toUpperCase().trim());
		return item;
	}
	
}
