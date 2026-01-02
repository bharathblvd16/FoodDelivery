package com.tap.servlet;

import java.io.IOException;

import com.tap.daoimpl.MenuDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String action = req.getParameter("action");

        if ("add".equals(action)) {

            // ONLY add needs restaurantId
            int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
            session.setAttribute("oldRestaurantId", restaurantId);

            addItemToCart(req, cart);

        } else if ("update".equals(action)) {

            updateItemOfCart(req, cart);

        } else if ("delete".equals(action)) {

            deleteItemFromCart(req, cart);
        }

        resp.sendRedirect("cart.jsp");
    }

    private void addItemToCart(HttpServletRequest req, Cart cart) {
        int itemId = Integer.parseInt(req.getParameter("itemId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
        Menu menu = menuDAOImpl.getMenu(itemId);

        CartItem cartItem = new CartItem(
                itemId,
                menu.getItemName(),
                menu.getPrice(),
                quantity
        );

        cart.addItem(cartItem);
    }

    private void updateItemOfCart(HttpServletRequest req, Cart cart) {
        int itemId = Integer.parseInt(req.getParameter("itemId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        // 🔴 IF quantity <= 0 → remove item
        if (quantity <= 0) {
            cart.removeItem(itemId);
        } else {
            cart.updateItem(itemId, quantity);
        }
    }


    private void deleteItemFromCart(HttpServletRequest req, Cart cart) {
        int itemId = Integer.parseInt(req.getParameter("itemId"));
        cart.removeItem(itemId);
    }
}
