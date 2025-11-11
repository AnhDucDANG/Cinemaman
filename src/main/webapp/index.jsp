<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="cinemanagment.model.Member" %>
<%
    // Lấy thông tin người dùng và vai trò từ session
    Member currentUser = (Member) session.getAttribute("currentUser");
    String userRole = (String) session.getAttribute("userRole"); 
    boolean isLoggedIn = (currentUser != null);
    
    // Tên hiển thị: Nếu đăng nhập, dùng username/fullname, ngược lại là Khách
    // Giả định Member có phương thức getUsername()
    String username = isLoggedIn ? currentUser.getUsername() : "Guest"; 
    
    // Đảm bảo userRole không bị null nếu đã đăng nhập
    if (isLoggedIn && userRole == null) {
        userRole = "Customer"; // Mặc định là Khách hàng nếu đăng nhập mà không có role
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>CineMan - Home</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; padding-top: 50px; background-color: #f4f4f4; }
        .container { width: 800px; margin: 0 auto; padding: 30px; border: 1px solid #ccc; border-radius: 8px; background-color: white; box-shadow: 0 4px 8px rgba(0,0,0,0.1); }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; border-bottom: 2px solid #007bff; padding-bottom: 10px; }
        .user-info { font-size: 1.1em; font-weight: bold; color: #007bff; }
        .role-tag { background-color: #dc3545; color: white; padding: 3px 8px; border-radius: 3px; font-size: 0.9em; margin-left: 10px; }
        .btn-group { margin-top: 20px; display: flex; flex-wrap: wrap; justify-content: center; }
        .btn-group button, .btn-group a { padding: 15px 30px; font-size: 18px; margin: 10px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; display: inline-block; min-width: 250px;}
        .btn-main { background-color: #28a745; color: white; }
        .btn-main:hover { background-color: #1e7e34; }
        .btn-secondary { background-color: #ffc107; color: #212529; }
        .btn-secondary:hover { background-color: #e0a800; }
        .btn-danger { background-color: #dc3545; color: white; }
        .btn-danger:hover { background-color: #c82333; }
        .btn-admin { background-color: #6f42c1; color: white; }
        .btn-admin:hover { background-color: #5a329e; }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>CineMan Management System</h1>
            <% if (isLoggedIn) { %>
                <div class="user-info">
                    Hello, <%= username %>! 
                    <span class="role-tag"><%= userRole %></span>
                    (<a href="<%= request.getContextPath() %>/LogoutServlet" class="btn-danger">Logout</a>)
                </div>
            <% } else { %>
                <div class="user-info">
                    <%-- SỬA ĐƯỜNG DẪN LOGIN và REGISTER theo cấu trúc /view/auth/ --%>
                    (<a href="<%= request.getContextPath() %>/view/auth/Login.jsp">Login</a> | 
                    <a href="<%= request.getContextPath() %>/customer?action=register">Register</a>)
                </div>
            <% } %>
        </div>

        <h2>Status: <%= isLoggedIn ? "Logged In" : "Guest (Not Logged In)" %></h2>
        <p>Select a function based on your role:</p>
        
        <div class="btn-group">
            
            <% 
                // --- CHỨC NĂNG DÀNH CHO KHÁCH HÀNG (MUA VÉ TRỰC TUYẾN) ---
                if (isLoggedIn && ("Customer".equals(userRole))) { 
            %>
                <a href="<%= request.getContextPath() %>/MovieSelectionServlet" class="btn-main">🎫 Online Ticket Purchase</a>
                <a href="thong_tin_thanh_vien.jsp" class="btn-secondary">👤 Manage Profile</a>
                <a href="lich_su_giao_dich.jsp" class="btn-secondary">📜 Transaction History</a>
                
            <% 
                // --- CHỨC NĂNG DÀNH CHO NHÂN VIÊN BÁN HÀNG ---
                } else if (isLoggedIn && ("SalesStaff".equals(userRole))) { 
            %>
                <a href="<%= request.getContextPath() %>/staff/ticket" class="btn-main">🎟️ POS - Sell Tickets</a>
                <a href="kiem_tra_the_thanh_vien.jsp" class="btn-secondary">💳 Check Member Card</a>
                
            <% 
                // --- CHỨC NĂNG DÀNH CHO QUẢN LÝ ---
                } else if (isLoggedIn && ("Manager".equals(userRole))) { 
            %>
                <%-- SỬ DỤNG CÁC ĐƯỜNG DẪN ĐẾN VIEW VÀ SERVLET QUẢN LÝ --%>
                <a href="<%= request.getContextPath() %>/manager/movie_management.jsp" class="btn-admin">🎬 Manage Movies & Showtimes</a>
                <a href="<%= request.getContextPath() %>/manager/user_management.jsp" class="btn-admin">👥 Manage Staff & Users</a>
                <a href="<%= request.getContextPath() %>/manager/statistics_report.jsp" class="btn-admin">📊 Reports & Statistics</a>
                
            <% 
                // --- CHỨC NĂNG DÀNH CHO KHÁCH CHƯA ĐĂNG NHẬP ---
                } else { 
            %>
                <a href="<%= request.getContextPath() %>/view/auth/RegistrationForm.jsp" class="btn-main">
                    📝 Register as Member
                </a>
                <a href="<%= request.getContextPath() %>/view/auth/Login.jsp" class="btn-secondary">
                    🔑 Log In
                </a>
                <button class="btn-danger" onclick="alert('Please log in as a staff member to access the POS system.')">
                    🎟️ Purchase Ticket (Staff Only)
                </button>
            <% } %>
            
        </div>
    </div>
</body>
</html>