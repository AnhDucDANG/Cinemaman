<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<% 
    // Retrieve information sent from MemberServlet
    String message = (String) request.getAttribute("message"); 
    String membershipCode = (String) request.getAttribute("membershipCode"); 
    
    // Ensure a default message if no attribute was set
    if (message == null) {
        message = "You have successfully registered your account!";
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registration Successful</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; padding-top: 50px; background-color: #e6f7ff; }
        .success-box { 
            width: 450px; 
            margin: 0 auto; 
            padding: 30px; 
            border: 2px solid #00c087; 
            border-radius: 10px; 
            background-color: #ffffff; 
            box-shadow: 0 4px 12px rgba(0, 192, 135, 0.3);
        }
        h1 { color: #00c087; font-size: 2em; margin-bottom: 15px; }
        p { font-size: 1.1em; color: #333; line-height: 1.6; }
        .code { font-size: 1.3em; font-weight: bold; color: #007bff; margin: 15px 0; padding: 10px; background-color: #f0f8ff; border-radius: 5px; display: inline-block; }
        .action-links a { 
            display: inline-block; 
            margin: 10px; 
            padding: 10px 20px; 
            text-decoration: none; 
            border-radius: 5px; 
            font-weight: bold;
        }
        .link-login { background-color: #007bff; color: white; }
        .link-home { background-color: #f0f0f0; color: #333; border: 1px solid #ccc; }
    </style>
</head>
<body>
    <div class="success-box">
        <h1>🎉 Member Registration Successful!</h1>
        
        <p><%= message %></p>
        
        <% if (membershipCode != null && !membershipCode.isEmpty()) { %>
            <p>Your Username is:</p>
            <div class="code"><%= membershipCode %></div>
        <% } %>
        
        <p>You can now log in to start buying tickets online.</p>

        <div class="action-links">
            <a href="<%= request.getContextPath() %>/view/auth/Login.jsp" class="link-login">Log In Now</a>
            <a href="<%= request.getContextPath() %>/index.jsp" class="link-home">Go to Homepage</a>
        </div>
    </div>
</body>
</html>