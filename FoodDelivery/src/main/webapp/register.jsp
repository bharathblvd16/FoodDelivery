<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Register | FoodieFast</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="styles.css">
</head>

<body>

<div class="form-container">
    <h2>Registration</h2>

    <!-- 🔴 Error / Success Message -->
    <% if (request.getAttribute("message") != null) { %>
        <p style="color:red; margin-bottom:12px;">
            <%= request.getAttribute("message") %>
        </p>
    <% } %>

    <form action="RegisterUserServlet" method="post">

        <label>Username</label>
        <input type="text" name="username"
               placeholder="Choose a username" required>

        <label>Password</label>
        <input type="password" name="password"
               placeholder="Create a password" required>

        <label>Confirm Password</label>
        <input type="password" name="confirmpassword"
               placeholder="Repeat password" required>

        <label>Email</label>
        <input type="email" name="email"
               placeholder="Enter your email" required>

        <label>Phone Number</label>
        <input type="tel" name="phone"
               placeholder="Enter your phone number" required>

        <label>Address</label>
        <input type="text" name="address"
               placeholder="Enter your address" required>

        <input type="submit" value="Register">
    </form>

    <p class="form-footer">
        Already have an account?
        <a href="login.jsp">Login</a>
    </p>
</div>

</body>
</html>
