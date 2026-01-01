/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.train.model;

/**
 *
 * @author Admin
 */

public class Train {
    private int trainId;
    private String trainName;
    private String source;
    private String destination;
    private double fare;

    public Train(int trainId, String trainName, String source, String destination, double fare) {
        this.trainId = trainId;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.fare = fare;
    }

    // Getters
    public int getTrainId() { return trainId; }
    public String getTrainName() { return trainName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public double getFare() { return fare; }
}
