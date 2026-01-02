package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.daoimpl.OrderDAOImpl;
import com.tap.daoimpl.OrderItemDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckOutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("loggedInUser");
        Cart cart = (Cart) session.getAttribute("cart");

        if (user == null) {
            session.setAttribute("redirectAfterLogin", "checkout");
            resp.sendRedirect("login.jsp");
            return;
        }

        if (cart == null || cart.getItems().isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        req.getRequestDispatcher("checkout.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("loggedInUser");
        Cart cart = (Cart) session.getAttribute("cart");

        int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
        String address = req.getParameter("address");
        String payment = req.getParameter("payment");

        if (payment == null) {
            payment = "COD";
        }

        if (user == null || cart == null || cart.getItems().isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        Order order = new Order(
                user.getUserId(),
                restaurantId,
                new Timestamp(System.currentTimeMillis()),
                cart.getTotalPrice(),
                address,
                "PLACED",
                payment
        );

        OrderDAOImpl orderDAO = new OrderDAOImpl();
        int orderId = orderDAO.addOrder(order);

        if (orderId == 0) {
            resp.sendRedirect("checkout.jsp?error=order_failed");
            return;
        }

        OrderItemDAOImpl orderItemDAO = new OrderItemDAOImpl();

        for (CartItem item : cart.getItems().values()) {
            OrderItem orderItem = new OrderItem(
                    orderId,
                    item.getItemId(),
                    item.getQuantity(),
                    item.getPrice() * item.getQuantity()
            );
            orderItemDAO.addOrderItem(orderItem);
        }

        cart.clear();
        session.removeAttribute("cart");

        resp.sendRedirect("orderconfirmation.jsp?orderId=" + orderId);
    }
}
