<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cinema Management System</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; padding-top: 50px; background-color: #f4f4f4; }
        .login-box { width: 350px; margin: 0 auto; padding: 20px; border: 1px solid #ccc; border-radius: 8px; background-color: white; box-shadow: 0 4px 8px rgba(0,0,0,0.1); }
        input[type="text"], input[type="password"] { width: 90%; padding: 10px; margin: 8px 0; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        input[type="submit"] { background-color: #007bff; color: white; padding: 10px 15px; border: none; border-radius: 4px; cursor: pointer; width: 90%; }
        input[type="submit"]:hover { background-color: #0056b3; }
        .error { color: red; margin-top: 10px; }
    </style>
</head>
<body>
    <div class="login-box">
        <h1>CineMan Login</h1>
        
        <%-- Display error message (if any) --%>
        <% 
            String errorMessage = (String) request.getAttribute("error"); // Đổi tên biến error thành errorMessage để rõ ràng hơn
            if (errorMessage != null) { 
        %>
            <p class="error">❌ <%= errorMessage %></p>
        <% 
            }
        %>

        <form action="<%= request.getContextPath() %>/LoginServlet" method="post">
            <label for="username">Username (Email/Phone):</label><br>
            <input type="text" id="username" name="username" required><br>

            <label for="password">Password:</label><br>
            <input type="password" id="password" name="password" required><br><br>

            <input type="submit" value="Login">
        </form>
        
        <p>Don't have an account? <a href="<%= request.getContextPath() %>/view/auth/RegistrationForm.jsp">Register</a></p>
    </div>
</body>
</html>