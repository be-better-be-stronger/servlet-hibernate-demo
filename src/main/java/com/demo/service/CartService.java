package com.demo.service;

import com.demo.entity.Cart;

public interface CartService {
	
    Cart getCartWithItems(Integer userId);

    void add(Integer userId, Integer productId, Integer qty);
    void updateQty(Integer userId, Integer cartItemId, Integer qty);
    void removeItem(Integer userId, Integer cartItemId);
    void clear(Integer userId);
}
