package com.tap.servlet;


import java.io.IOException;

import com.tap.daoimpl.UserDAOImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callingLoginUserServlet")
public class LoginUserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        UserDAOImpl userDAO = new UserDAOImpl();
        User user = userDAO.getUserByEmail(email);

        if (user == null) {
            req.setAttribute("error", "You are not registered. Please register.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }

        if (!user.getPassword().equals(password)) {
            req.setAttribute("error", "Invalid email or password");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }

        // ✅ LOGIN SUCCESS
        HttpSession session = req.getSession();
        session.setAttribute("loggedInUser", user);

        userDAO.updateLastLogin(user.getUserId());

        // 🔁 Redirect to intended page
        String redirectAfterLogin =
                (String) session.getAttribute("redirectAfterLogin");

        if (redirectAfterLogin != null) {
            session.removeAttribute("redirectAfterLogin");
            resp.sendRedirect(redirectAfterLogin);
        } else {
            resp.sendRedirect("restaurant");
        }
    }
}
