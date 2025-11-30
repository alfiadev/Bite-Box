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
import com.bitebox.model.OrderHistory;
import com.bitebox.model.Orders;
import com.bitebox.model.OrderItem;
import com.bitebox.model.User;
import com.daoimpl.CartDaoImp;
import com.daoimpl.OrderDaoImp;
import com.daoimpl.OrderHistoryDaoImp;
import com.daoimpl.OrderItemDaoImp;

@WebServlet("/OrderSuccessServlet")
public class OrderSuccessServlet extends HttpServlet {

    private CartDaoImp cartDao = new CartDaoImp();
    private OrderDaoImp orderDao = new OrderDaoImp();
    private OrderItemDaoImp orderItemDao = new OrderItemDaoImp();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");
        int userId = user.getUserId();
        int restaurantId = (int) session.getAttribute("restaurantId");
        String address = (String) session.getAttribute("address");
        String modeOfPayment = (String) session.getAttribute("modeOfPayment");

        List<Cart> cartItems = cartDao.getCartByUser(userId);
        if (cartItems == null || cartItems.isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        double totalAmount = 0.0;
        for (Cart c : cartItems) {
            totalAmount += c.getPrice() * c.getQuantity();
        }

        // 1️⃣ Create and save order
        Orders order = new Orders();
        order.setRestaurantId(restaurantId);
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setModeOfPayment(modeOfPayment);
        order.setStatus("Confirmed");

        orderDao.addOrder(order);

        // 2️⃣ Get latest orderId
        int orderId = orderDao.getLatestOrderIdByUser(userId);

        // 3️⃣ Save order items
        for (Cart c : cartItems) {
            OrderItem item = new OrderItem();
            item.setOrderId(orderId);
            item.setUserId(userId);
            item.setMenuId(c.getMenuId());
            item.setQuantity(c.getQuantity());
            item.setName(c.getName());
            item.setItemPrice(c.getPrice());
            orderItemDao.addOrderItem(item);   
            
           
        }
        
        OrderHistory history = new OrderHistory();
        history.setOrderId(orderId);
        history.setUserId(userId);

        OrderHistoryDaoImp historyDao = new OrderHistoryDaoImp();
        historyDao.addOrderHistory(history);


         // 4️⃣ Clear cart
            cartDao.clearCart(userId);
     

        // 5️⃣ Redirect to success page
        RequestDispatcher rd = req.getRequestDispatcher("ordersuccess.jsp");
        rd.forward(req, resp);
    }
}
