package com.rideapp.controller;

import com.google.gson.Gson;
import com.rideapp.dao.RatingDAO;
import com.rideapp.model.Rating;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/rating")
public class RatingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private RatingDAO ratingDAO = new RatingDAO();
    private Gson gson = new Gson();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Rating rating = gson.fromJson(req.getReader(), Rating.class);
        ratingDAO.addRating(rating);
        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson("Rating Submitted"));
    }
}