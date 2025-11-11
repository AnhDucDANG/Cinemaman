<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng Ký Thành Viên</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f4; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .register-container { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 0 15px rgba(0, 0, 0, 0.2); width: 400px; }
        h2 { text-align: center; color: #333; }
        label { display: block; margin: 10px 0 5px; font-weight: bold; }
        input[type="text"], input[type="email"], input[type="password"] {
            width: 100%; padding: 10px; margin-bottom: 20px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;
        }
        input[type="submit"] {
            width: 100%; background-color: #007bff; color: white; padding: 12px; border: none; border-radius: 4px; cursor: pointer; font-size: 16px;
        }
        input[type="submit"]:hover { background-color: #0056b3; }
        .error-message { color: #a94442; background-color: #f2dede; border: 1px solid #ebccd1; padding: 10px; border-radius: 4px; margin-bottom: 15px; }
    </style>
</head>
<body>

    <div class="register-container">
        <h2>Đăng Ký Thành Viên CineMan</h2>
        
        <%-- Hiển thị thông báo lỗi từ Servlet (nếu có) --%>
        <% String error = (String) request.getAttribute("error"); 
           if (error != null && !error.isEmpty()) { %>
            <div class="error-message"><%= error %></div>
        <% } %>

        <%-- Form gửi dữ liệu đến MemberServlet --%>
        <form action="<%= request.getContextPath() %>/customer?action=register" method="POST">
            <label for="fullname">Họ và Tên (*)</label>
            <input type="text" id="fullname" name="fullname" placeholder="Nhập họ và tên đầy đủ" required>
            
            <label for="email">Email (Dùng làm Tên đăng nhập) (*)</label>
            <input type="email" id="email" name="email" placeholder="Ví dụ: yourname@email.com" required>
            
            <label for="phone">Số điện thoại (*)</label>
            <input type="text" id="phone" name="phone" placeholder="Nhập số điện thoại" required>

            <label for="password">Mật khẩu (*)</label>
            <input type="password" id="password" name="password" placeholder="Nhập mật khẩu (tối thiểu 6 ký tự)" required>
            
            <input type="submit" value="HOÀN TẤT ĐĂNG KÝ">
        </form>
        
        <p style="text-align: center; margin-top: 20px;"><a href="<%= request.getContextPath() %>/index.jsp">Quay lại Trang Chủ</a></p>
    </div>

</body>
</html>