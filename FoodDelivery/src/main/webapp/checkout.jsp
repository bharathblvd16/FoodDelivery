<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Cart, com.tap.model.CartItem" %>

<%
    Cart cart = (Cart) session.getAttribute("cart");
    if (cart == null || cart.getItems().isEmpty()) {
        response.sendRedirect("cart.jsp");
        return;
    }

    double subtotal = cart.getTotalPrice();
    double deliveryFee = 40;
    double tax = subtotal * 0.05;
    double total = subtotal + deliveryFee + tax;
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout | FoodieFast</title>
    <link rel="stylesheet" href="styles.css?v=<%= System.currentTimeMillis() %>">
</head>

<body>

<!-- Navbar -->
<nav class="navbar">
    <a href="restaurant" class="nav-brand">
      <svg class="icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" style="width: 28px; height: 28px;">
        <path d="M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"></path>
      </svg>
      FoodieFast
    </a>
    <div class="nav-links">
        <a href="restaurant" class="nav-item">Restaurants</a>
        <a href="cart.jsp" class="nav-item">Cart</a>
        <a href="index.jsp" class="nav-item">Logout</a>
    </div>
</nav>

<div class="restaurant-container">
    <!-- Form wraps the entire layout for JS-free submission -->
    <form action="checkout" method="post" class="checkout-wrapper">
        
        <!-- REQUIRED Hidden Field -->
        <input type="hidden" name="restaurantId" value="<%= session.getAttribute("oldRestaurantId") %>">

        <!-- Left Column: Forms -->
        <div class="checkout-details">
            
            <!-- Delivery Address -->
            <div class="checkout-section">
                <div class="section-title">
                    <svg viewBox="0 0 24 24" width="24" height="24" stroke="currentColor" stroke-width="2" fill="none" stroke-linecap="round" stroke-linejoin="round" class="icon"><path d="M21 10c0 7-9 13-9 13s-9-6-9-13a9 9 0 0 1 18 0z"></path><circle cx="12" cy="10" r="3"></circle></svg>
                    Delivery Address
                </div>
                
                <div style="display: grid; gap: 1rem;">
                     <input type="text" name="address" placeholder="Enter complete delivery address" required style="margin-bottom: 0;">
                </div>
            </div>

            <!-- Payment Method -->
            <div class="checkout-section">
                <div class="section-title">
                    <svg viewBox="0 0 24 24" width="24" height="24" stroke="currentColor" stroke-width="2" fill="none" stroke-linecap="round" stroke-linejoin="round" class="icon"><rect x="1" y="4" width="22" height="16" rx="2" ry="2"></rect><line x1="1" y1="10" x2="23" y2="10"></line></svg>
                    Payment Method
                </div>
                
                <div class="payment-methods">
                    <label class="payment-card selected">
                        <input type="radio" name="payment" value="CARD" checked style="width: auto; margin:0;">
                         <div class="payment-icon">
                            <svg viewBox="0 0 24 24" width="20" height="20" stroke="currentColor" stroke-width="2" fill="none"><rect x="1" y="4" width="22" height="16" rx="2" ry="2"></rect><line x1="1" y1="10" x2="23" y2="10"></line></svg>
                        </div>
                        <div style="flex-grow: 1;">
                            <span style="font-weight: 700; display: block;">Credit / Debit Card</span>
                            <span style="font-size: 0.85rem; color: var(--text-muted);">Pay securely with your card</span>
                        </div>
                    </label>

                    <label class="payment-card">
                         <input type="radio" name="payment" value="UPI" style="width: auto; margin:0;">
                        <div class="payment-icon">
                             <svg viewBox="0 0 24 24" width="20" height="20" stroke="currentColor" stroke-width="2" fill="none"><path d="M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72 12.84 12.84 0 0 0 .7 2.81 2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45 12.84 12.84 0 0 0 2.81.7A2 2 0 0 1 22 16.92z"></path></svg>
                        </div>
                        <div>
                            <span style="font-weight: 700; display: block;">UPI / Wallets</span>
                             <span style="font-size: 0.85rem; color: var(--text-muted);">Google Pay, PhonePe, Paytm</span>
                        </div>
                    </label>

                    <label class="payment-card">
                         <input type="radio" name="payment" value="COD" style="width: auto; margin:0;">
                        <div class="payment-icon">
                             <svg viewBox="0 0 24 24" width="20" height="20" stroke="currentColor" stroke-width="2" fill="none"><path d="M12 1v22M17 5H9.5a3.5 3.5 0 0 0 0 7h5a3.5 3.5 0 0 1 0 7H6"></path></svg>
                        </div>
                        <div>
                            <span style="font-weight: 700; display: block;">Cash on Delivery</span>
                             <span style="font-size: 0.85rem; color: var(--text-muted);">Pay when you receive your order</span>
                        </div>
                    </label>
                </div>
            </div>

        </div>

        <!-- Right Column: Order Summary -->
        <div class="checkout-section order-summary-sticky">
             <div class="section-title">
                <svg viewBox="0 0 24 24" width="24" height="24" stroke="currentColor" stroke-width="2" fill="none" stroke-linecap="round" stroke-linejoin="round" class="icon"><path d="M6 2L3 6v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V6l-3-4z"></path><line x1="3" y1="6" x2="21" y2="6"></line><path d="M16 10a4 4 0 0 1-8 0"></path></svg>
                Order Summary
            </div>

            <% for (CartItem item : cart.getItems().values()) { %>
                <div class="summary-item">
                    <span><%= item.getItemName() %> x <%= item.getQuantity() %></span>
                    <span>₹<%= item.getPrice() * item.getQuantity() %></span>
                </div>
            <% } %>

            <div class="summary-item last"></div>

            <div class="summary-row">
                <span class="text-muted">Subtotal</span>
                <span>₹<%= subtotal %></span>
            </div>
             <div class="summary-row">
                <span class="text-muted">Delivery Fee</span>
                <span>₹<%= deliveryFee %></span>
            </div>
            <div class="summary-row" style="margin-bottom: 1.5rem;">
                <span class="text-muted">Tax (5%)</span>
                <span>₹<%= String.format("%.2f", tax) %></span>
            </div>

            <div class="summary-total">
                <span>Total</span>
                <span style="color: #8e44ad;">₹<%= String.format("%.2f", total) %></span>
            </div>

            <button type="submit" class="checkout-btn">Place Order</button>
            <p style="text-align: center; margin-top: 1rem; font-size: 0.85rem; color: var(--text-muted);">
                By placing an order, you agree to our Terms and Conditions.
            </p>

        </div>
    </form>
</div>

</body>
</html>
