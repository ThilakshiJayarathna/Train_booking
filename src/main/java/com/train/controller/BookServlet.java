/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */


/*
package com.train.controller;


import com.train.dao.BookingDAO;

import com.train.model.User;

import javax.servlet.annotation.WebServlet;

import javax.servlet.http.*;

import java.io.IOException;

import javax.servlet.ServletException;



@WebServlet("/BookServlet")

public class BookServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 

            throws ServletException, IOException {

        

        // 1. Get the Train ID from the URL

        int trainId = Integer.parseInt(request.getParameter("id"));

        

        // 2. Get the logged-in User from the Session (Set during login)

        HttpSession session = request.getSession();

        User currentUser = (User) session.getAttribute("user");



        if (currentUser != null) {

            BookingDAO bookingDAO = new BookingDAO();

            boolean success = bookingDAO.saveBooking(currentUser.getId(), trainId);



            if (success) {

                response.sendRedirect("dashboard.jsp?message=BookingSuccessful");

            } else {

                response.sendRedirect("dashboard.jsp?message=Error");

            }

        } else {

            // If session expired, send to login

            response.sendRedirect("login.jsp");

        }

    }

}

*/

package com.train.controller;

import com.train.dao.BookingDAO;
import com.train.model.Booking;
import com.train.model.User;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/BookServlet")
public class BookServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Check Login
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("user");

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // 2. Get Params
        try {
            int trainId = Integer.parseInt(request.getParameter("id"));
            BookingDAO bookingDAO = new BookingDAO();

            // 3. Save to DB
            boolean success = bookingDAO.saveBooking(currentUser.getId(), trainId);

            if (success) {
                // 4. Retrieve the full ticket details (JOINED Data)
                Booking ticket = bookingDAO.getLatestBooking(currentUser.getId());
                
                // 5. Send data to JSP
                request.setAttribute("ticket", ticket);
                request.getRequestDispatcher("ticket.jsp").forward(request, response);
            } else {
                response.sendRedirect("dashboard.jsp?message=ErrorBookingFailed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("dashboard.jsp?message=ErrorInvalidRequest");
        }
    }
}