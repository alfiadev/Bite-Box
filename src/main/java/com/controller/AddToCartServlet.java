package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.bitebox.model.Cart;
import com.bitebox.model.User;
import com.daoimpl.CartDaoImp;


@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {
	
	
	private CartDaoImp cartDao=new CartDaoImp();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 
		HttpSession session =req.getSession(false);
		
		if(session ==null|| session.getAttribute("loggedInUser")==null) {
		
		resp.sendRedirect("login.jsp");
		return;
		
     }	
		
		User user =(User) session.getAttribute("loggedInUser");
		int userId=user.getUserId();
		
		String action=req.getParameter("action");
		if (action==null) action ="add";
		
		switch(action) {
		
		case "add":
			
			try {
				  int menuId=Integer.parseInt(req.getParameter("menuId"));
				  String name =req.getParameter("name");
				  double price =Double.parseDouble(req.getParameter("price"));
				  String imagePath=req.getParameter("imagePath");
				  int quantity=Integer.parseInt(req.getParameter("quantity"));
				  
				  Cart existingCart= cartDao.getCartItem(userId,menuId);
				  
				  if(existingCart != null) {
					  
					  int newQuantity = existingCart.getQuantity()+ quantity;
					  cartDao.updateQuantity(existingCart.getCartId(),newQuantity);
					  System.out.println("Updated existing item quantity: " + newQuantity);
					  
					  
				  }
				  else {
					  
				  Cart cart = new Cart(0, userId, menuId, quantity, name, price, imagePath);
                  cartDao.addToCart(cart);
                  System.out.println("Added new item to cart: " + name);
			
				  } 
				  
				  }
			catch(Exception e) {
				e.printStackTrace();
			}
			resp.sendRedirect("cart");
		    break;
		
		case "update":
			
			try {
				
				int cartId=Integer.parseInt(req.getParameter("cartId"));
				int quantity=Integer.parseInt(req.getParameter("quantity"));
				
				cartDao.updateQuantity(cartId,quantity);		
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			resp.sendRedirect("cart");
		   break;
		
		   
		 case "delete":
             try {
                 int cartId = Integer.parseInt(req.getParameter("cartId"));
                 cartDao.deleteFromCart(cartId);
             } catch (Exception e) {
                 e.printStackTrace();
             }
             resp.sendRedirect("cart");
             break;

         default:
             resp.sendRedirect("cart");
     }
		}
		
		
	
		
}



