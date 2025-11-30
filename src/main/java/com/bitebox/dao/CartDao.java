package com.bitebox.dao;

import java.util.List;
import com.bitebox.model.Cart;

public interface CartDao {
    void addToCart(Cart cart);
    void updateCart(Cart cart);
    void deleteFromCart(int cartId);
    List<Cart> getCartByUser(int userId);
    void clearCart(int userId);
    public Cart getCartItem(int userId, int menuId);
    public void updateQuantity(int cartId, int quantity);
    

}
