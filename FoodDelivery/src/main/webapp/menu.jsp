<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import= "java.util.List, com.tap.model.Menu" %>
<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Menu</title>

  <!-- External CSS -->
  <link rel="stylesheet" href="styles.css" />
</head>

<body>
  <!-- Navbar -->
  <nav class="navbar">
    <a href="restaurant.html" class="nav-brand">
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

  <div class="restaurant-container">
    <h2>Our Menu</h2>

    <div class="menu-list">
      <!-- Item 1 -->
      <% 
      List<Menu> menuByRestaurant = (List<Menu>)request.getAttribute("menuByRestaurant");
      for(Menu menu :menuByRestaurant)
      {
    	  %>
    	  
    	  <div class="restaurant-card">
        <div class="image-wrapper">
          <img src="<%= menu.getImageURL() %>" alt="<%=menu.getItemName() %>" loading="lazy" />
        </div>
        <div class="restaurant-details">
        <h3><%= menu.getItemName() %></h3>
          <h3><%=menu.getCuisineType() %></h3>
          <div class="restaurant-meta">
            <span class="badge rating">⭐<%=menu.getRating() %> </span>
            
          </div>
          <p><%= menu.getDescription() %></p>
          <div class="menu-footer">
            <span class="price">₹<%=menu.getPrice() %></span>
            
            <form action="cart">
            	<input type="hidden" name="itemId" value="<%=menu.getMenuId()%>">
            	<input type="hidden" name="restaurantId" value="<%=menu.getRestaurantId()%>">
            	<input type="hidden" name="quantity" value="1">
            	<input type="hidden" name="action" value="add">
                <input type="submit" value="Add to Cart"> 	
            </form>
          </div>
        </div>
      </div>
    	  
    	  <% 
      }
      %>
      

      
      

    </div>

    <div class="logout-box">
      <form action="restaurant">
        <button type="submit" class="logout-btn">Back to Restaurants</button>
      </form>
    </div>
  </div>
</body>

</html>