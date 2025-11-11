<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng ký Thành công</title>
    <style>
        .success-box { width: 400px; margin: 50px auto; padding: 20px; border: 2px solid green; border-radius: 5px; text-align: center; }
        .success-box h2 { color: green; }
    </style>
</head>
<body>
    <div class="success-box">
        <h2>🎉 Đăng ký Thành công!</h2>
        <p>Chúc mừng, bạn đã trở thành thành viên của CineMan.</p>
        <p>Bạn có thể sử dụng Email/Số điện thoại và mật khẩu đã đăng ký để đăng nhập.</p>
        <br>
        <p><a href="<%= request.getContextPath() %>/view/thanhvien/Login.jsp">Chuyển đến trang Đăng nhập</a></p>
        <p><a href="<%= request.getContextPath() %>/">Quay lại Trang Chủ</a></p>
    </div>
</body>
</html>