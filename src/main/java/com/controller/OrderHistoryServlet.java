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

import com.bitebox.model.OrderItem;
import com.bitebox.model.User;
import com.daoimpl.OrderItemDaoImp;

@WebServlet("/OrderHistoryServlet")
public class OrderHistoryServlet extends HttpServlet {

    private OrderItemDaoImp orderItemDao = new OrderItemDaoImp();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");
        int userId = user.getUserId();

        // Fetch all order items for this user
        List<OrderItem> orderItems = orderItemDao.getOrderItemsByUserId(userId);

        req.setAttribute("orderItems", orderItems);

        RequestDispatcher rd = req.getRequestDispatcher("orderhistory.jsp");
        rd.forward(req, resp);
    }
}
