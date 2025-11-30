package com.bitebox.model;

public class Cart {
    private int cartId;
    private int userId;
    private int menuId;
    private int quantity;
    private String name;
    private double price;
    private String imagePath;
    
    // Constructors
    public Cart() {}

    public Cart( int cartId, int userId, int menuId, int quantity, String name, double price, String imagePath) {
        this.cartId = cartId;
        this.userId = userId;
        this.menuId = menuId;
        this.quantity = quantity;
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
       
    }

    // Getters & Setters
    public int getCartId() { return cartId; }
    public void setCartId(int cartId) { this.cartId = cartId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getMenuId() { return menuId; }
    public void setMenuId(int menuId) { this.menuId = menuId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    
  
}
