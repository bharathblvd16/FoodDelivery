<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login | FoodieFast</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="styles.css">
</head>

<body>

<div class="form-container">
    <h2>User Login</h2>

    <!-- 🔴 Error Message -->
    <% if (request.getAttribute("error") != null) { %>
        <p style="color: red; margin-bottom: 12px;">
            <%= request.getAttribute("error") %>
        </p>
    <% } %>

    <form action="callingLoginUserServlet" method="post">

        <label>Email</label>
        <input type="email" name="email"
               placeholder="Enter your email"
               required>

        <label>Password</label>
        <input type="password" name="password"
               placeholder="Enter your password"
               required>

        <input type="submit" value="Login">
    </form>

    <p class="form-footer">
        New user?
        <a href="register.html">Register</a>
    </p>
</div>

</body>
</html>
