package com.bitebox.dao;

import java.util.List;

import com.bitebox.model.OrderHistory;

public interface OrderHistoryDao {
	
	    boolean addOrderHistory(OrderHistory history);
	    List<OrderHistory> getAllOrderHistory();
	    List<OrderHistory> getOrderHistoryByUserId(int userId);
}
