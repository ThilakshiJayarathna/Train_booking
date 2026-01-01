/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
package com.train.model;

import java.util.Date;

public class Booking {
    private int bookingId;
    private User user;   
    private Train train; 
    private Date travelDate;
    private String status;


    // Add this to handle the "simple" booking creation in your DAO
public Booking(int bookingId, User user, Train train) {
    this.bookingId = bookingId;
    this.user = user;
    this.train = train;
}

    public Booking(int aInt, Object object, Train t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // --- ADD THESE GETTERS BELOW ---
    public int getBookingId() { return bookingId; }
    public User getUser() { return user; }
    public Train getTrain() { return train; }
    public Date getTravelDate() { return travelDate; }
    public String getStatus() { return status; }

    public void displayTicket() {
        System.out.println("Passenger: " + user.getUsername());
        System.out.println("Train: " + train.getTrainName());
    }
}

*/

package com.train.model;

import java.sql.Date; // Use sql.Date for database dates

public class Booking {
    private int bookingId;
    private User user;    
    private Train train; 
    private Date bookingDate;
    private String status;

    // Default Constructor
    public Booking() {}

    // Full Constructor
    public Booking(int bookingId, User user, Train train, Date bookingDate, String status) {
        this.bookingId = bookingId;
        this.user = user;
        this.train = train;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    // Getters
    public int getBookingId() { return bookingId; }
    public User getUser() { return user; }
    public Train getTrain() { return train; }
    public Date getBookingDate() { return bookingDate; }
    public String getStatus() { return status; }
}
