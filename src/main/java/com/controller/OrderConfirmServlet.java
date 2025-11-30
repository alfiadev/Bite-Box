package com.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.bitebox.model.Cart;
import com.bitebox.model.User;
import com.daoimpl.CartDaoImp;

@WebServlet("/OrderConfirmServlet")
public class OrderConfirmServlet  extends HttpServlet{
	
	  private CartDaoImp cartDao = new CartDaoImp();
	 @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session=req.getSession(false);
		
		if(session ==null||session.getAttribute("loggedInUser") ==null) {
			resp.sendRedirect("login.jsp");
			return;
		}
		
		
		User user=(User) session.getAttribute("loggedInUser");
		int userId=user.getUserId();
		
		
		List<Cart> cartItem=cartDao.getCartByUser(userId);
		String address = (String) session.getAttribute("address");
        String paymentMode = (String) session.getAttribute("paymentMode");

		
		 double total=0.0;
		if(cartItem !=null) {
			
		  for(Cart item: cartItem) {
			 
			total=total+item.getPrice() *item.getQuantity();
			
		  }
			
		}
		req.setAttribute("cartItem", cartItem);
		req.setAttribute("total", total);
		req.setAttribute("address", address);
        req.setAttribute("paymentMode", paymentMode);

		
		RequestDispatcher rd = req.getRequestDispatcher("orderConfirmation.jsp");
		rd.forward(req, resp);
				
				
				
			
	}

}
