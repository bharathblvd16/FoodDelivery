<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import = "java.util.List, com.tap.model.Restaurant" %>
    
    
    <!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Premium Restaurants</title>
  <link rel="stylesheet" href="styles.css" />
</head>

<body>
  <!-- Navbar -->
  <nav class="navbar">
    <a href="restaurant" class="nav-brand">
      <svg class="icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5">
        <path d="M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"></path>
      </svg>
      FoodieFast
    </a>
    <div class="nav-links">
      <a href="restaurant" class="nav-item">Restaurants</a>
      <a href="cart.html" class="nav-item cart-icon-wrapper">
        <svg class="icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" style="width: 22px; height: 22px;">
          <circle cx="9" cy="21" r="1"></circle>
          <circle cx="20" cy="21" r="1"></circle>
          <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
        </svg>
        <span id="nav-cart-count" class="cart-badge">0</span>
      </a>
      <a href="#" class="nav-item" title="Profile">
        <svg class="icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" style="width: 22px; height: 22px;">
          <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
          <circle cx="12" cy="7" r="4"></circle>
        </svg>
      </a>
      <a href="index.html" class="nav-item">Logout</a>
    </div>
  </nav>

  <div class="hero-section">
    <div class="hero-content">
      <h1 class="hero-title">Experience the<br>Magic of Food</h1>
      <p style="font-size: 1.25rem; font-weight: 500; margin-bottom: 2.5rem; opacity: 0.9;">Delicious meals delivered to your doorstep with a touch of magic.</p>
      
      <!-- Search Bar -->
      <div class="search-container">
        <svg class="icon search-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor">
          <circle cx="11" cy="11" r="8"></circle>
          <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
        </svg>
        <input type="text" id="restaurant-search" class="search-input" placeholder="Search for restaurants or cuisines...">
      </div>
    </div>
  </div>

  <div class="restaurant-container">
    <h2 style="margin-bottom: 1.5rem;">Top Picks for You</h2>

    <div class="restaurant-grid" id="restaurant-grid">
    
    <% List<Restaurant> allRestaurants = (List<Restaurant>)request.getAttribute("allRestaurants");
    for(Restaurant restaurant :allRestaurants)
    {
    	
    
    %>
      <!-- Restaurant 1: Biryani 1 -->
     
      <a href="menu?restaurantId=<%= restaurant.getRestaurantId() %>">
   			 <div class="restaurant-card" data-name="Paradise Biryani" data-category="biryani">
        <div class="image-wrapper">
          <img src="<%= restaurant.getImageURL() %>" alt="<%= restaurant.getName() %>" loading="lazy" />
        </div>
        <div class="restaurant-details">
          <h3><%= restaurant.getName() %></h3>
          <div class="restaurant-meta">
            <span class="badge rating">
              <svg class="icon icon-star" viewBox="0 0 24 24">
                <path d="M12 2l3.09 6.26L22 9.27l-5 4.87L18.18 22 12 18.56 5.82 22 7 14.14 2 9.27l6.91-1.01z" />
              </svg>
              <%= restaurant.getRating() %>
            </span>
            <span class="badge time"><%= restaurant.getDeliveryTime() %></span>
            <span class="badge location"><%= restaurant.getAddress() %></span>
          </div>
          <p><%= restaurant.getCuisineType() %></p>
          
        </div>
      </div>
      
      </a>
      <% } %>

      
      

    </div>
  </div>

</body>

</html>
    
    
    
    
    
    
    
    
    
    
    
    
    

    
    
 
    

      

   
