package com.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bitebox.dao.RestaurantDao;
import com.bitebox.model.Restaurant;
import com.daoimpl.RestaurantDaoImp;
import com.sun.net.httpserver.Request;

@WebServlet("/restaurants")
public class RestaurantServlet extends HttpServlet{
  
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		RestaurantDao dao=	new RestaurantDaoImp();
		
		List<Restaurant> restaurants = dao.getAllRestaurant();
		
		 req.setAttribute("restaurants" ,  restaurants);
		 RequestDispatcher rd= req.getRequestDispatcher("welcome.jsp");
		 rd.forward(req,resp);
		
		}
}
