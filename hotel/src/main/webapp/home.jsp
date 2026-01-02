<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="java.util.List,com.hotel.models.Restaurant,com.hotel.models.User"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>FoodNest | Food Delivery</title>
<link rel="stylesheet" href="index.css" >

</head>

<body>

	<!-- NAVIGATION -->
	<nav class="navbar">
		<div class="nav-container">
			<div class="logo">
				Food<span class="logo-accent">Nest</span>
			</div>

			<ul class="nav-links">
				<li><a href="restaurant">Home</a></li>
				<li><a href="#restaurants">Restaurants</a></li>
				<li><a href="#">Help</a></li>
			</ul>

			<div class="nav-right">
				<a href="cart" class="cart-icon">🛒</a>

				<%
        User user = (User) session.getAttribute("user");
        if (user == null) {
      %>
				<a href="login.jsp" class="btn btn-primary">Login</a>
				<% } else { %>
				<span class="user-greeting">Hi, <%= user.getUsername() %></span> <a
					href="logout" class="btn btn-secondary">Logout</a>
				<% } %>
			</div>
		</div>
	</nav>

	<!-- HERO -->
	<section class="hero">
		<div class="hero-content">
			<h1>Find the best restaurants in your area</h1>
			<p>Order food from favourite restaurants near you</p>
		</div>
	</section>

	<!-- RESTAURANTS -->
	<section class="restaurants-section" id="restaurants">
		<div class="container">
			<div class="section-title">
				<h2>Restaurants with online food delivery</h2>
				<p>Top rated restaurants near you</p>
			</div>

			<div class="restaurant-grid">
				<%
        List<Restaurant> restaurants =
            (List<Restaurant>) request.getAttribute("allRestaurants");

        for (Restaurant restaurant : restaurants) {
      %>

				<a href="menu?restaurantId=<%= restaurant.getRestaurantId() %>"
					class="restaurant-card">
					<div class="image-wrapper">
						<img src="<%= restaurant.getImagePath() %>"
							alt="<%= restaurant.getName() %>" class="restaurant-image">
					</div>

					<div class="restaurant-info">
						<h3 class="restaurant-name"><%= restaurant.getName() %></h3>
						<p class="restaurant-cuisine"><%= restaurant.getCuisineType() %></p>

						<div class="restaurant-details">
							<span class="rating-badge"> <span>★</span> <span><%= restaurant.getRating() %></span>
							</span> <span class="delivery-time"> <%= restaurant.getDeliveryTime() %>
								mins
							</span>
						</div>
					</div>
				</a>

				<% } %>
			</div>
		</div>
	</section>

	<!-- FOOTER -->
	<footer class="footer">
		<div class="footer-content">
			<div class="footer-brand">FoodNest</div>
			<p>© 2026 FoodNest. All rights reserved.</p>
		</div>
	</footer>

</body>
</html>