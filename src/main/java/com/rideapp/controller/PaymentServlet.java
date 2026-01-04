package com.rideapp.controller;

import com.google.gson.Gson;
import com.rideapp.dao.PaymentDAO;
import com.rideapp.model.Payment;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/payment")
public class PaymentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private PaymentDAO paymentDAO = new PaymentDAO();
    private Gson gson = new Gson();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Payment payment = gson.fromJson(req.getReader(), Payment.class);
        paymentDAO.processPayment(payment);
        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson("Payment Successful"));
    }
}