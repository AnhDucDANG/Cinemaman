<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="cinemanagment.model.Member" %>
<%
    // Lấy thông tin người dùng từ session
    Member currentUser = (Member) session.getAttribute("currentUser");
    boolean isLoggedIn = (currentUser != null);
    String username = isLoggedIn ? currentUser.getFullname() : "Khách";
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang Chủ - CineMan</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; padding-top: 50px; background-color: #f4f4f4; }
        .container { width: 700px; margin: 0 auto; padding: 30px; border: 1px solid #ccc; border-radius: 8px; background-color: white; box-shadow: 0 4px 8px rgba(0,0,0,0.1); }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; border-bottom: 2px solid #007bff; padding-bottom: 10px; }
        .user-info { font-size: 1.1em; font-weight: bold; color: #007bff; }
        .btn-group button, .btn-group a { padding: 15px 30px; font-size: 18px; margin: 10px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; display: inline-block; }
        .btn-main { background-color: #28a745; color: white; }
        .btn-main:hover { background-color: #1e7e34; }
        .btn-secondary { background-color: #ffc107; color: #212529; }
        .btn-secondary:hover { background-color: #e0a800; }
        .btn-logout { background-color: #dc3545; color: white; }
        .btn-logout:hover { background-color: #c82333; }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Hệ Thống Quản Lý CineMan</h1>
            <% if (isLoggedIn) { %>
                <div class="user-info">
                    Xin chào, <%= username %>! (<a href="<%= request.getContextPath() %>/LogoutServlet" class="btn-logout">Đăng Xuất</a>)
                </div>
            <% } else { %>
                <div class="user-info">
                    (<a href="<%= request.getContextPath() %>/view/thanhvien/Login.jsp">Đăng Nhập</a>)
                </div>
            <% } %>
        </div>

        <h2>Trạng thái: <%= isLoggedIn ? "Thành viên đã đăng nhập" : "Khách chưa đăng nhập" %></h2>
        <p>Chọn chức năng bạn muốn thực hiện:</p>
        
        <div class="btn-group">
            
            <% if (isLoggedIn) { %>
                <a href="mua_ve.jsp" class="btn-main">🎫 Mua Vé Trực Tuyến</a>
                <a href="thong_tin_thanh_vien.jsp" class="btn-secondary">👤 Quản Lý Hồ Sơ</a>
                <a href="lich_su_giao_dich.jsp" class="btn-secondary">📜 Lịch Sử Giao Dịch</a>
            <% } else { %>
                <button class="btn-main" onclick="location.href='<%= request.getContextPath() %>/view/thanhvien/RegisterView.jsp'">
                    📝 Đăng Ký Thành Viên
                </button>
                
                <button class="btn-secondary" onclick="alert('Chức năng bán vé tại quầy (Nhân viên) chưa được triển khai!')">
                    🎟️ Bán Vé Tại Quầy
                </button>
            <% } %>
            
        </div>
    </div>
</body>
</html>