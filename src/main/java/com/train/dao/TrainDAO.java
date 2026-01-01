/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.train.dao;

/**
 *
 * @author Admin
 */

import com.train.model.Booking;
import com.train.model.Train;
import com.train.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainDAO {
    // This method fetches all trains from the database
    public List<Train> getAllTrains() {
        List<Train> trainList = new ArrayList<>();
        String query = "SELECT * FROM trains";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                // We encapsulate the row data into a Train Object
                Train train = new Train(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getDouble("fare")
                );
                trainList.add(train);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return trainList;
    }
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
}
