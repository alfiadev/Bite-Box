package com.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.bitebox.model.User;
import com.daoimpl.UserDaoImp;

@WebServlet("/signup")
public class SignUpServlet extends HttpServlet {
 
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		
		HttpSession session= req.getSession();		
		String name=req.getParameter("name");
		String userName=req.getParameter("userName");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		
		UserDaoImp dao = new UserDaoImp();
		
		boolean isRegisterd= dao.registerUser(name, email, userName, password);
		
		if(isRegisterd) {
		
			session.setAttribute("SignUpSuccess", "Account created successfully! Please login.");
			resp.sendRedirect("login.jsp");
			
		}
		else {
			
			req.setAttribute("errorMessage", "Signup failed! Try again.");
			RequestDispatcher rd=req.getRequestDispatcher("signup.jsp");
			rd.forward(req, resp);
		}
	}
       protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.sendRedirect("signup.jsp");
	}
       
       
}
