/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.train.service;

/**
 *
 * @author Admin
 */
import com.train.model.Train;
import java.util.List;

public class TrainService {
    
    // Polymorphism: Search by Route
    public List<Train> search(String source, String destination) {
        // SQL: SELECT * FROM trains WHERE source=? AND destination=?
        return null; 
    }

    // Overloading: Search by Train ID specifically
    public Train search(int trainId) {
        // SQL: SELECT * FROM trains WHERE id=?
        return null;
    }
}