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
import com.bitebox.model.OrderItem;
import com.bitebox.model.Orders;
import com.bitebox.model.User;
import com.daoimpl.CartDaoImp;
import com.daoimpl.OrderDaoImp;
import com.daoimpl.OrderItemDaoImp;



@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet{
	
	
	
	
	 @Override
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        // show address & payment form
	        RequestDispatcher rd = req.getRequestDispatcher("checkout.jsp");
	        rd.forward(req, resp);
	    }
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	/*	HttpSession session = req.getSession(false);
		if(session==null||session.getAttribute("loggedInUser")==null) {
			resp.sendRedirect("login.jsp");
			return;
		}*/
		HttpSession session = req.getSession(false);
		String address=req.getParameter("address");
		String modeOfPayment = req.getParameter("modeOfPayment");
		
		

        // Save temporarily in session
        session.setAttribute("address", address);
        session.setAttribute("modeOfPayment", modeOfPayment);

        // Redirect to confirmation servlet
        resp.sendRedirect("OrderConfirmServlet");
   }

}
