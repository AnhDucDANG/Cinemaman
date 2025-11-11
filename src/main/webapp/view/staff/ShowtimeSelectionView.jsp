<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, cinemanagment.model.Showtime" %>
<% 
    List<Showtime> showtimes = (List<Showtime>) request.getAttribute("showtimes"); 
    // Lấy movie title nếu cần thiết
    String movieTitle = "Phim Đang Chọn"; // Cần lấy thêm từ Servlet nếu muốn hiển thị
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>POS - 2. Chọn Suất Chiếu</title>
</head>
<body>
    <div class="container">
        <h1>Bước 2: Chọn Suất Chiếu</h1>
        <h2>Phim: <%= movieTitle %></h2>
        
        <% if (showtimes != null && !showtimes.isEmpty()) { %>
            <table class="showtime-table">
                <thead>
                    <tr>
                        <th>Phòng</th>
                        <th>Giờ Bắt Đầu</th>
                        <th>Giá Cơ Bản</th>
                        <th>Hành Động</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Showtime st : showtimes) { %>
                        <tr>
                            <td><%= st.getRoomId() %></td>
                            <td><%= st.getStartTime() %></td>
                            <td><%= String.format("%,.0f VNĐ", st.getBasePrice()) %></td>
                            <td>
                                <a href="<%= request.getContextPath() %>/staff/ticket?action=selectSeat&showtimeId=<%= st.getId() %>" class="btn btn-primary">
                                    Chọn Ghế →
                                </a>
                            </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        <% } else { %>
            <p class="alert alert-info">Không tìm thấy suất chiếu nào cho phim này.</p>
        <% } %>
        
        <div class="footer-actions">
            <a href="<%= request.getContextPath() %>/staff/ticket?action=selectMovie" class="btn btn-secondary">← Quay lại chọn Phim</a>
        </div>
    </div>
</body>
</html>