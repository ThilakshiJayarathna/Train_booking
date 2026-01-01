<%-- 
    Document   : login
    Created on : Jan 1, 2026, 1:19:45 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Train Booking Login</title>
    </head>
    <body style="margin:0; padding:0; font-family:Arial, sans-serif; background-color:#f2f2f2;">

        <div style="
             width:350px;
             margin:100px auto;
             padding:25px;
             background-color:#ffffff;
             border-radius:8px;
             box-shadow:0 0 10px rgba(0,0,0,0.1);
             text-align:center;">

            <h2 style="margin-bottom:20px; color:#333;">Train Booking Login</h2>

            <form action="LoginServlet" method="POST">

                <div style="margin-bottom:15px; text-align:left;">
                    <label style="font-weight:bold;">Username</label><br>
                    <input type="text" name="txt_user" required
                           style="
                           width:100%;
                           padding:8px;
                           margin-top:5px;
                           border:1px solid #ccc;
                           border-radius:4px;">
                </div>

                <div style="margin-bottom:20px; text-align:left;">
                    <label style="font-weight:bold;">Password</label><br>
                    <input type="password" name="txt_pass" required
                           style="
                           width:100%;
                           padding:8px;
                           margin-top:5px;
                           border:1px solid #ccc;
                           border-radius:4px;">
                </div>

                <button type="submit"
                        style="
                        width:100%;
                        padding:10px;
                        background-color:#007bff;
                        color:white;
                        border:none;
                        border-radius:4px;
                        font-size:16px;
                        cursor:pointer;">
                    Login
                </button>

            </form>

            <% if(request.getParameter("error") != null) { %>
                <p style="color:red; margin-top:15px;">
                    Invalid credentials!
                </p>
            <% } %>

        </div>

    </body>
</html>
