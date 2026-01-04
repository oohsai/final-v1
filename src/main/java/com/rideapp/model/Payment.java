package com.rideapp.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "payments")
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int payment_id;

    private int ride_id;
    private double amount;
    private String method; // 'cash', 'card'
    private String status; // 'completed'

    @Temporal(TemporalType.TIMESTAMP)
    private Date payment_date = new Date();

    public Payment() {}
    public Payment(int ride_id, double amount, String method) {
        this.ride_id = ride_id;
        this.amount = amount;
        this.method = method;
        this.status = "completed";
    }

    public int getRide_id() { return ride_id; }
    public void setRide_id(int ride_id) { this.ride_id = ride_id; }
    
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
}