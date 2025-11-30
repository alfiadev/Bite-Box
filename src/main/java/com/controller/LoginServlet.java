
package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.bitebox.dao.UserDao;
import com.bitebox.model.User;
import com.daoimpl.UserDaoImp;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	static int count=3;
 
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession();
		//session.invalidate();  // clear previous session data
		//session = req.getSession(true);


	
		resp.setContentType("text/html");
		
		
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		
		
		Integer count=(Integer) session.getAttribute("count");
		if (count ==null) {
			count =3;
		}
		
		if(count<=0) {
			req.setAttribute("error", "\"Too many failed attempts. Please try again later! ");
			RequestDispatcher rd= req.getRequestDispatcher("login.jsp");
			rd.forward(req, resp);
			return;
		}
		
		
		UserDaoImp dao= new UserDaoImp();
		User user= dao.validateUser(email,password);
		
		
		if(user != null) {
			
			
			 session.setAttribute("count", 3);
			 session.setAttribute("loggedInUser",user);
			
			resp.sendRedirect("restaurants");
		}
		else {

			count--;
			
			session.setAttribute("count", count);
			 req.setAttribute("error","Invalid email or password. " + count + " attempt(s) left.");

			RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
			rd.forward(req, resp);
		}
		
	}	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.sendRedirect("login.jsp");
	}
}

