<%-- 
    Document   : dashboard
    Created on : Jan 1, 2026, 1:54:22?PM
    Author     : Admin
--%>
<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
        return; // Stop rendering the rest of the page
    }
%>
<%@page import="java.util.List"%>
<%@page import="com.train.model.Train"%>
<html>
    <head>
        <title>Train Dashboard</title>
    </head>

    <body style="
          margin:0;
          padding:0;
          font-family:Arial, sans-serif;
          background-color:#f4f6f8;">

        <!-- Navigation Bar -->
        <div style="
             background-color:#1f3c88;
             color:white;
             padding:15px 30px;
             display:flex;
             justify-content:space-between;
             align-items:center;
             box-shadow:0 2px 6px rgba(0,0,0,0.2);">

            <!-- Left Title -->
            <div style="
                 font-size:22px;
                 font-weight:bold;">
                Train Booking System
            </div>

            <!-- Right User Section -->
            <div style="
                 display:flex;
                 align-items:center;
                 gap:20px;">

                <div style="
                     background-color:rgba(255,255,255,0.15);
                     padding:6px 12px;
                     border-radius:20px;
                     font-size:14px;">
                    Logged in as:
                    <span style="font-weight:bold;">
                        <%= ((com.train.model.User)session.getAttribute("user")).getUsername() %>
                    </span>
                </div>

                <a href="LogoutServlet"
                   style="
                   background-color:#dc3545;
                   color:white;
                   padding:8px 16px;
                   text-decoration:none;
                   border-radius:4px;
                   font-size:14px;
                   font-weight:bold;">
                    Logout
                </a>
            </div>

        </div>

        <!-- Page Title -->
        <h2 style="
            text-align:center;
            margin-top:30px;
            color:#333;">
            Available Trains
        </h2>

        <!-- Table Container -->
        <div style="
             padding:20px 30px;
             display:flex;
             justify-content:center;">

            <table border="1" cellpadding="10" cellspacing="0"
                   style="
                   width:90%;
                   background-color:white;
                   border-collapse:collapse;
                   box-shadow:0 0 10px rgba(0,0,0,0.1);
                   text-align:center;">

                <tr style="
                    background-color:#e9ecef;
                    font-weight:bold;">
                    <th>Name</th>
                    <th>Source</th>
                    <th>Destination</th>
                    <th>Fee</th>
                    <th>Action</th>
                </tr>

                <% 
                    List<Train> trains = (List<Train>) request.getAttribute("trainList");
                    if(trains != null) {
                        for(Train t : trains) { 
                %>
                <tr>
                    <td><%= t.getTrainName() %></td>
                    <td><%= t.getSource() %></td>
                    <td><%= t.getDestination() %></td>
                    <td>Rs: <%= t.getFare() %></td>
                    <td>
                        <a href="BookServlet?id=<%= t.getTrainId() %>"
                           style="
                           background-color:#28a745;
                           color:white;
                           padding:6px 14px;
                           text-decoration:none;
                           border-radius:4px;
                           font-size:14px;">
                            Book Now
                        </a>
                    </td>
                </tr>
                <% 
                        }
                    } 
                %>

            </table>
        </div>

    </body>
</html>
