package com.bitebox.model;

public class OrderItem {
	
	   private int orderItemId;
	    private int menuId;
	    private int userId;
	    private int orderId;
	    private int quantity;
	    private String name;
	    private double rating;
	    private double itemPrice;
	    private String imagePath;
	    
	    
	    public OrderItem() {
	    	
	    }
	    
		public OrderItem(int orderItemId, int menuId, int userId, int orderId, int quantity, String name, double rating,
				double itemPrice) {
			super();
			this.orderItemId = orderItemId;
			this.menuId = menuId;
			this.userId = userId;
			this.orderId = orderId;
			this.quantity = quantity;
			this.name = name;
			this.rating = rating;
			this.itemPrice = itemPrice;
		}


		public int getOrderItemId() {
			return orderItemId;
		}


		public void setOrderItemId(int orderItemId) {
			this.orderItemId = orderItemId;
		}


		public int getMenuId() {
			return menuId;
		}


		public void setMenuId(int menuId) {
			this.menuId = menuId;
		}


		public int getUserId() {
			return userId;
		}


		public void setUserId(int userId) {
			this.userId = userId;
		}


		public int getOrderId() {
			return orderId;
		}


		public void setOrderId(int orderId) {
			this.orderId = orderId;
		}


		public int getQuantity() {
			return quantity;
		}


		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}


		public String getName() {
			return name;
		}


		public void setName(String name) {
			this.name = name;
		}


		public double getRating() {
			return rating;
		}


		public void setRating(double rating) {
			this.rating = rating;
		}


		public double getItemPrice() {
			return itemPrice;
		}


		public void setItemPrice(double itemPrice) {
			this.itemPrice = itemPrice;
		}
		
		public String getImagePath() {
		    return imagePath;
		}

		public void setImagePath(String imagePath) {
		    this.imagePath = imagePath;
		}

	    
		
	    
}
