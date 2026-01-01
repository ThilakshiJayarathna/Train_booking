/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.train.controller;

import java.io.IOException;
import com.train.dao.TrainDAO;      // Link to your DAO
import com.train.model.Train;      // Link to your Train model
import java.util.List;             // Link to the Java List utility
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Admin
 */
@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        TrainDAO trainDAO = new TrainDAO();
        List<Train> allTrains = trainDAO.getAllTrains();
        
        // Pass the list to the JSP page
        request.setAttribute("trainList", allTrains);
        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
    
}

