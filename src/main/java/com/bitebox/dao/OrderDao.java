package com.bitebox.dao;

import java.util.List;

import com.bitebox.model.Orders;

public interface OrderDao {
  
	void addOrder(Orders orders);
	void updateOrder(Orders orders);
	Orders getOrder(int orderId);
	void deleteOrder(int orderId);
	List<Orders> getAllOrders();
	public int getLatestOrderIdByUser(int userId);
	
		
	
}
