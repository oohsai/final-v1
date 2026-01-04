package com.rideapp.model;

import javax.persistence.*;

@Entity
@Table(name = "ratings")
public class Rating {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rating_id;

    private int ride_id;
    private int score; // 1-5
    private String comment;

    public Rating() {}
    public Rating(int ride_id, int score, String comment) {
        this.ride_id = ride_id;
        this.score = score;
        this.comment = comment;
    }
    
    // Getters and Setters omitted for brevity but standard
}