/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.train.model;

/**
 *
 * @author Admin
 */

public class User {
    // Encapsulation: private fields cannot be accessed directly from outside
    private int id;
    private String username;
    private String password;
    private String role;

    // Constructor
    public User(int id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Encapsulation: Public getters and setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public int getId() {
    return id;
}
    public void  setId(int id){
        this.id=id;
    }
    public String getRole() { return role; }
    public String getPassword() { return password; }
}  

