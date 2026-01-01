/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.train.service;

/**
 *
 * @author Admin
 */

import com.train.model.User;

public interface AuthService {
    // Abstraction: We define WHAT it does, not HOW it does it.
    User login(String username, String password);
}
