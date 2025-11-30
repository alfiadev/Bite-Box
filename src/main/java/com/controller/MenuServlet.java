package com.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bitebox.dao.MenuDao;
import com.bitebox.dao.RestaurantDao;
import com.bitebox.model.Menu;
import com.bitebox.model.Restaurant;
import com.daoimpl.MenuDaoImp;
import com.daoimpl.RestaurantDaoImp;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("restaurantId");
        System.out.println("restaurantId param received = " + idParam); // ✅ debug print

        if (idParam == null || idParam.isEmpty()) {
            resp.getWriter().println("Error: restaurantId is missing in request URL!");
            return;
        }

        int restaurantId = Integer.parseInt(idParam);
        
        System.out.println("Converted restaurantId = " + restaurantId);
        
        // ✅ Step 1: Store restaurantId in session (so we can reuse it later)
        req.getSession().setAttribute("restaurantId", restaurantId);


        // ✅ Step 1: Fetch restaurant
        RestaurantDaoImp restaurantDao = new RestaurantDaoImp();
        Restaurant restaurant = restaurantDao.getRestaurantById(restaurantId);
        if (restaurant == null) {
            req.setAttribute("error", "Restaurant not found");
        } else {
            req.setAttribute("restaurant", restaurant);
        }

        // ✅ Step 2: Fetch menus for that restaurant
        MenuDaoImp menuDao = new MenuDaoImp();
        List<Menu> menuList = menuDao.getMenuByRestaurantId(restaurantId);
        System.out.println("Menus found = " + menuList.size());
        req.setAttribute("menuList", menuList);

        // ✅ Step 3: Forward to JSP
        RequestDispatcher dispatcher = req.getRequestDispatcher("menu.jsp");
        dispatcher.forward(req, resp);
    }
}


