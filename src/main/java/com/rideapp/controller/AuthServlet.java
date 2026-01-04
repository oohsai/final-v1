package com.rideapp.controller;

import com.google.gson.Gson;
import com.rideapp.dao.UserDAO;
import com.rideapp.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/auth")
public class AuthServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO = new UserDAO();
    private Gson gson = new Gson();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try {
            User userRequest = gson.fromJson(req.getReader(), User.class);
            
            // If role is provided, it is a Registration request
            if (userRequest.getRole() != null && !userRequest.getRole().isEmpty()) {
                userDAO.saveUser(userRequest);
                resp.getWriter().write(gson.toJson("Registration Successful"));
            } 
            // Otherwise, it is a Login request
            else {
                User user = userDAO.login(userRequest.getEmail(), userRequest.getPassword());
                if (user != null) {
                    resp.getWriter().write(gson.toJson(user));
                } else {
                    resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    resp.getWriter().write(gson.toJson("Invalid Credentials"));
                }
            }
        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write(gson.toJson("Error: " + e.getMessage()));
            e.printStackTrace();
        }
    }
}