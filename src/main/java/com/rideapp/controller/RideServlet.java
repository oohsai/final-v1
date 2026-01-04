package com.rideapp.controller;

import com.google.gson.Gson;
import com.rideapp.dao.RideDAO;
import com.rideapp.model.Ride;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/rides")
public class RideServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private RideDAO rideDAO = new RideDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idParam = req.getParameter("id");
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        if (idParam != null) {
            // Polling specific ride
            Ride ride = rideDAO.getRide(Integer.parseInt(idParam));
            resp.getWriter().write(gson.toJson(ride));
        } else {
            // Driver List
            List<Ride> rides = rideDAO.getAvailableRides();
            resp.getWriter().write(gson.toJson(rides));
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Ride ride = gson.fromJson(req.getReader(), Ride.class);
        ride.setStatus("requested");
        
        rideDAO.createRide(ride); 
        
        resp.setContentType("application/json");
        // Return object so frontend gets ID
        resp.getWriter().write(gson.toJson(ride));
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Ride updateRequest = gson.fromJson(req.getReader(), Ride.class);
        String status = updateRequest.getStatus();
        
        if ("ongoing".equals(status)) {
            rideDAO.updateRideStatus(updateRequest.getRide_id(), 0, "ongoing");
        } 
        else if ("completed".equals(status)) {
            // Mock Fare Calculation: $15.50
            rideDAO.updateRideStatusAndFare(updateRequest.getRide_id(), "completed", 15.50);
        } 
        else if ("cancelled".equals(status)) {
            rideDAO.updateRideStatus(updateRequest.getRide_id(), 0, "cancelled");
        }
        else {
            // Accept
            rideDAO.updateRideStatus(updateRequest.getRide_id(), updateRequest.getDriver_id(), status);
        }
        
        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson("Status updated to " + status));
    }
}