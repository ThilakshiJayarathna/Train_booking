<%-- 
    Document   : ticket
    Created on : Jan 1, 2026
--%>
<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<%@page import="com.train.model.Booking"%>
<%@page import="com.train.model.User"%>
<html>
<head>
    <title>Booking Confirmed</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f8; text-align: center; padding-top: 50px; }
        .ticket-box { 
            border: 2px dashed #1f3c88; 
            padding: 30px; 
            width: 400px; 
            background: #fff; 
            display: inline-block;
            text-align: left;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }
        .header { text-align: center; color: #1f3c88; margin-bottom: 20px; }
        .row { margin-bottom: 10px; border-bottom: 1px solid #eee; padding-bottom: 5px; }
        .label { font-weight: bold; width: 120px; display: inline-block; }
        .btn { padding: 10px 20px; background: #1f3c88; color: white; text-decoration: none; border-radius: 5px; }
    </style>
</head>
<body>

    <% 
        Booking b = (Booking) request.getAttribute("ticket");
        User u = (User) session.getAttribute("user");
        
        if(b != null) {
    %>

    <div class="ticket-box">
        <h2 class="header">OFFICIAL TRAIN TICKET</h2>
        
        <div class="row"><span class="label">Booking ID:</span> #<%= b.getBookingId() %></div>
        <div class="row"><span class="label">Booking Date:</span> <%= b.getBookingDate() %></div>
        <div class="row"><span class="label">Status:</span> <span style="color:green; font-weight:bold;"><%= b.getStatus() %></span></div>
        
        <br>
        
        <div class="row"><span class="label">User ID:</span> <%= u.getId() %></div>
        <div class="row"><span class="label">Passenger:</span> <%= u.getUsername() %></div>
        
        <br>
        
        <div class="row"><span class="label">Train ID:</span> <%= b.getTrain().getTrainId() %></div>
        <div class="row"><span class="label">Train Name:</span> <%= b.getTrain().getTrainName() %></div>
        <div class="row"><span class="label">From:</span> <%= b.getTrain().getSource() %></div>
        <div class="row"><span class="label">To:</span> <%= b.getTrain().getDestination() %></div>
        <div class="row"><span class="label">Price:</span> LKR <%= b.getTrain().getFare() %></div>
    </div>

    <br><br>
    <a href="<%= request.getContextPath() %>/DashboardServlet" class="btn">Back to Dashboard</a>
    
    <% } else { %>
        <h3>Error: No ticket found.</h3>
        <a href="dashboard">Go Back</a>
    <% } %>

</body>
</html>