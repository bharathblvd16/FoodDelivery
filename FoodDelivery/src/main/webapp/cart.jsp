<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Cart, com.tap.model.CartItem" %>

<%
    Cart cart = (Cart) session.getAttribute("cart");
    if (cart == null) {
        cart = new Cart();
        session.setAttribute("cart", cart);
    }

    Map<Integer, CartItem> items = cart.getItems();
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Your Cart | FoodieFast</title>
    <link rel="stylesheet" href="styles.css?v=<%= System.currentTimeMillis() %>">
</head>

<body>

<!-- Navbar -->
<nav class="navbar">
    <a href="restaurant" class="nav-brand">FoodieFast</a>
    <div class="nav-links">
        <a href="restaurant">Restaurants</a>
        <a href="cart.jsp">Cart (<%= items.size() %>)</a>
        <a href="index.jsp">Logout</a>
    </div>
</nav>

<div class="restaurant-container">
    <h2>Your Cart</h2>

    <% if (items.isEmpty()) { %>
        <div style="text-align:center; margin-top:40px;">
            <p>Your cart is empty</p>
            <a href="restaurant" class="checkout-btn">Browse Restaurants</a>
        </div>
    <% } else { %>

        <% for (CartItem item : items.values()) { %>
            <div class="cart-item">

                <div class="cart-item-info">
                    <h4><%= item.getItemName() %></h4>
                    <p>₹<%= item.getPrice() %></p>
                </div>

                <div class="cart-item-actions">

                    <!-- 🔽 DECREASE (DELETE IF QTY = 1) -->
                    <a href="cart?action=update&itemId=<%= item.getItemId() %>&quantity=<%= item.getQuantity() - 1 %>"
                       class="qty-btn" title="Decrease">
                        −
                    </a>

                    <span class="qty-count"><%= item.getQuantity() %></span>

                    <!-- 🔼 INCREASE -->
                    <a href="cart?action=update&itemId=<%= item.getItemId() %>&quantity=<%= item.getQuantity() + 1 %>"
                       class="qty-btn" title="Increase">
                        +
                    </a>

                    <!-- 🗑 REMOVE -->
                    <a href="cart?action=delete&itemId=<%= item.getItemId() %>"
                       class="qty-btn delete" title="Remove">
                        🗑
                    </a>
                </div>

            </div>
        <% } %>

        <!-- Cart Summary -->
        <div class="cart-summary">
            <h3>Total: ₹<%= cart.getTotalPrice() %></h3>

            <a href="checkout" class="checkout-btn">Proceed to Checkout</a>

            <div style="margin-top:15px;">
                <a href="menu?restaurantId=<%= session.getAttribute("oldRestaurantId") %>">
                    Add more items
                </a>
            </div>
        </div>

    <% } %>
</div>

</body>
</html>
