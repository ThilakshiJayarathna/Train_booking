/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.train.model;

/**
 *
 * @author Admin
 */


// Inheritance: Customer 'is-a' User
public class Customer extends User {
    private int loyaltyPoints;

    public Customer(int id, String username, String password, int loyaltyPoints) {
        super(id, username, password, "Customer"); // calls User constructor
        this.loyaltyPoints = loyaltyPoints;
    }

    public int getLoyaltyPoints() { return loyaltyPoints; }
}   

