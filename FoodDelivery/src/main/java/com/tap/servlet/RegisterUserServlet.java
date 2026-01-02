package com.tap.servlet;

import java.io.IOException;

import com.tap.daoimpl.UserDAOImpl;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterUserServlet")
public class RegisterUserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmpassword");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String address = req.getParameter("address");

        // 1️⃣ Password match validation
        if (!password.equals(confirmPassword)) {
            req.setAttribute("message", "Passwords do not match");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        UserDAOImpl userDAO = new UserDAOImpl();

        // 2️⃣ Email already exists check
        if (userDAO.getUserByEmail(email) != null) {
            req.setAttribute("message", "Email already registered");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        // 3️⃣ Create user
        User user = new User(username, password, email, phone, address);
        int result = userDAO.addUser(user);

        if (result > 0) {
            // ✅ Registration success → login
            resp.sendRedirect("login.jsp");
        } else {
            req.setAttribute("message", "Registration failed. Try again.");
            RequestDispatcher rd = req.getRequestDispatcher("register.jsp");
            rd.forward(req, resp);
        }
    }
}
