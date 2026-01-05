package com.demo.service;

import java.util.List;

import com.demo.dto.OrderDetailDTO;
import com.demo.entity.Order;

public interface OrderService {
	
	Integer placeOrder(Integer userId);        // cart(DB) -> order
    OrderDetailDTO getDetail(Integer userId, Integer orderId);

    List<Order> listMyOrders(Integer userId, Integer page, Integer size);
    long countMyOrders(Integer userId);
    
    void cancelOrder(Integer userId, Integer orderId);
}
