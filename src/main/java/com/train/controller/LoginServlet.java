/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.train.controller;

// These imports will appear after you do Step 1
import com.train.model.User;
import com.train.service.AuthService;
import com.train.service.AuthServiceImpl;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    // This is Polymorphism: Interface reference = Implementation object
    private AuthService authService = new AuthServiceImpl();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Get user input from the JSP login form
        String user = request.getParameter("txt_user");
        String pass = request.getParameter("txt_pass");

        // 2. Validate using your service (Abstraction)
        User loggedInUser = authService.login(user, pass);

        if (loggedInUser != null) {
            // 3. Success: Store the User object in a Session
            HttpSession session = request.getSession();
            session.setAttribute("user", loggedInUser);
            
            // 4. Redirect to the Dashboard
            response.sendRedirect("DashboardServlet");
        } else {
            // 5. Failure: Send back to login with an error flag
            response.sendRedirect("login.jsp?error=1");
        }
    }

    // Standard Servlet methods that call processRequest
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
    
   