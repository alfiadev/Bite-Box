package com.bitebox.dao;

import java.util.List;

import com.bitebox.model.OrderItem;

public interface OrderItemDao {
	  void	addOrderItem(OrderItem item);
	  void	updateOrderItem(OrderItem item);
	  OrderItem	getOrderItem(int itemId);
	  void	deleteOrderItem(int  itemId);
	  List<OrderItem> getAllOrderItem();
	  List<OrderItem> getOrderItemsByUserId(int userId);
}