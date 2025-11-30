package com.bitebox.model;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class Restaurant {
   
	int restaurantId;
	String name;
    String imagePath;
	String address;
	String phone;
	LocalDateTime eta;
	boolean isActive;
	double rating;
	int restaurantOwnerId; // FK → users.userId
	String cuisineType ;
	
	public Restaurant() {
		
	}

	public Restaurant(String name, String imagePath, String address, String phone, LocalDateTime eta,
			boolean isActive, double rating, int restaurantOwnerId,String cuisineType) {
		super();
		
		this.name = name;
		this.imagePath = imagePath;
		this.address = address;
		this.phone = phone;
		this.eta = eta;
		this.isActive = isActive;
		this.rating = rating;
		this.restaurantOwnerId = restaurantOwnerId;
		this. cuisineType= cuisineType;
	}

	
	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public LocalDateTime getEta() {
		return eta;
	}

	public void setEta(LocalDateTime eta) {
		this.eta = eta;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	public int getRestaurantOwnerId() {
		return restaurantOwnerId;
	}

	public void setRestaurantOwnerId(int restaurantOwnerId) {
		this.restaurantOwnerId = restaurantOwnerId;
	}
	public String  getCuisineType() {
		return cuisineType;
	}

	public void setgetCuisineType(String cuisineType) {
		this.cuisineType = cuisineType;
	}
	
}
