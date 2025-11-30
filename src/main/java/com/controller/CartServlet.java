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

@WebServlet("/cart")
public class CartServlet  extends HttpServlet{
  
	CartDaoImp cartDao= new CartDaoImp();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 
		HttpSession session = req.getSession(false);
		
		if(session==null || session.getAttribute("loggedInUser")==null) {
			
			resp.sendRedirect("login.jsp");
			return;
		}
		
		User user=(User) session.getAttribute("loggedInUser");
		
		int userId=user.getUserId();
		List <Cart> cartItems=cartDao.getCartByUser(userId);
		req.setAttribute("cartItems", cartItems);
		RequestDispatcher rd=req.getRequestDispatcher("cart.jsp");
		rd.forward(req, resp);
	}
	
	 @Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        // keep existing behaviour (or call doGet(req, resp))
	        doGet(req, resp);
	    }
	

}

