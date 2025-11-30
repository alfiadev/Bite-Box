package com.bitebox.dao;

import java.util.List;

import com.bitebox.model.Restaurant;

public interface RestaurantDao {

	 void addRestaurant(Restaurant restaurant);
	 Restaurant getRestaurant(int restaurantId);
	 void deleteRestaurant(int restaurantId);
	 void updateRestaurant(Restaurant restaurant);
	 List<Restaurant> getAllRestaurant();
	 Restaurant getRestaurantById(int restaurantId);

	 
	 
}
