/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Admin
 */

/*

package com.train.dao;
import com.train.model.Booking;
import com.train.model.Train;
import com.train.util.DBConnection;
import java.sql.*;

public class BookingDAO {
    public boolean saveBooking(int userId, int trainId) {
        String sql = "INSERT INTO bookings (user_id, train_id, booking_date, status) VALUES (?, ?, CURDATE(), 'Confirmed')";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, userId);
            ps.setInt(2, trainId);
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public Booking getLatestBooking(int userId) {
    // We use a SQL JOIN to get Train info along with the Booking info
    String sql = "SELECT b.id, t.name, t.source, t.destination, t.fare " +
                 "FROM bookings b JOIN trains t ON b.train_id = t.id " +
                 "WHERE b.user_id = ? ORDER BY b.id DESC LIMIT 1";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            // Reconstruct the Train object
            Train t = new Train(0, rs.getString("name"), rs.getString("source"), 
                                rs.getString("destination"), rs.getDouble("fare"));
            
            // Return a new Booking object (The user info comes from session later)
            return new Booking(rs.getInt("id"), null, t);
        }
    } catch (Exception e) { e.printStackTrace(); }
    return null;
}
}

*/

package com.train.dao;

import com.train.model.Booking;
import com.train.model.Train;
import com.train.util.DBConnection;
import java.sql.*;

public class BookingDAO {

    // 1. Save the booking
    public boolean saveBooking(int userId, int trainId) {
        String sql = "INSERT INTO bookings (user_id, train_id, booking_date, status) VALUES (?, ?, CURDATE(), 'Confirmed')";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, userId);
            ps.setInt(2, trainId);
            
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. Fetch the latest booking details (The JOIN logic)
    public Booking getLatestBooking(int userId) {
        // Joining bookings (b) and trains (t)
        String sql = "SELECT b.id AS booking_id, b.booking_date, b.status, " +
                     "t.id AS train_id, t.name, t.source, t.destination, t.fare " +
                     "FROM bookings b " +
                     "JOIN trains t ON b.train_id = t.id " +
                     "WHERE b.user_id = ? " +
                     "ORDER BY b.id DESC LIMIT 1";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // 1. Create Train Object
                Train t = new Train(
                    rs.getInt("train_id"),
                    rs.getString("name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getDouble("fare")
                );
                
                // 2. Create Booking Object
                // Note: We pass 'null' for User here because we already have the User in the Session
                return new Booking(
                    rs.getInt("booking_id"),
                    null, 
                    t,
                    rs.getDate("booking_date"),
                    rs.getString("status")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}