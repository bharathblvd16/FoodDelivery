<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>

<%
    // Address from request or session
    String address = request.getParameter("address");
    if (address == null) {
        address = (String) session.getAttribute("address");
    }
    if (address == null) {
        address = "Reminder: You can track your order in My Orders";
    }

    // Payment method (optional)
    String payment = request.getParameter("payment");
    if (payment == null) {
        payment = "Cash on Delivery";
    }

    // Estimated Delivery Time (Now + 45 mins)
    Calendar calendar = Calendar.getInstance();
    calendar.add(Calendar.MINUTE, 45);
    String deliveryTime = String.format(
            "%02d:%02d",
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE)
    );
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Confirmed | FoodieFast</title>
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
        <a href="index.jsp" class="nav-item">Logout</a>
    </div>
</nav>

<div class="restaurant-container">
    <div class="confirmation-wrapper">
        <div class="confirmation-card">

            <!-- Success Icon -->
            <div class="success-icon-wrapper">
                <svg class="success-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="3" stroke-linecap="round" stroke-linejoin="round">
                    <polyline points="20 6 9 17 4 12"></polyline>
                </svg>
            </div>

            <!-- Message -->
            <h1 class="confirmation-title">
                Order Placed Successfully 🎉
            </h1>

            <p class="confirmation-subtitle">
                Your food is being prepared and will be delivered soon.
            </p>

            <!-- Order Details -->
            <div class="order-details-grid">

                <div class="detail-item">
                    <label>Estimated Delivery</label>
                    <p class="text-success"><%= deliveryTime %></p>
                </div>

                <div class="detail-item">
                    <label>Payment Method</label>
                    <p><%= payment %></p>
                </div>

                <div class="detail-item" style="grid-column: span 2;">
                    <label>Delivery Address</label>
                    <p><%= address %></p>
                </div>

            </div>

            <!-- Button -->
            <a href="restaurant" class="checkout-btn">
                Continue Shopping
            </a>

        </div>
    </div>
</div>

</body>
</html>
