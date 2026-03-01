package com.javaexpress.service;

import java.util.List;

import com.javaexpress.dto.CartItemRequestDto;
import com.javaexpress.dto.CartItemResponseDTO;

public interface CartService {

	CartItemResponseDTO addToCart(CartItemRequestDto request);
	
	List<CartItemResponseDTO> getUserCart(Long userId);
	
	void removeItem(Long userId,Long productId);
	
	CartItemResponseDTO updateQuanity(CartItemRequestDto request);
	
	void clearCart(Long userId);
}
