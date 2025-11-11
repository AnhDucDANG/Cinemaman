<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, cinemanagment.model.Movie" %>
<% 
    // Lấy danh sách phim từ Servlet
    List<Movie> movies = (List<Movie>) request.getAttribute("movies"); 
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>POS - 1. Chọn Phim</title>
    <link rel="stylesheet" href=".../styles/pos_style.css"> <%-- Giả định có file CSS --%>
</head>
<body>
    <div class="container">
        <h1>Bước 1: Chọn Phim Đang Chiếu</h1>
        <p>Vui lòng chọn phim để bán vé cho khách hàng.</p>
        
        <% if (movies != null && !movies.isEmpty()) { %>
            <ul class="movie-list">
                <% for (Movie movie : movies) { %>
                    <li>
                        <strong><%= movie.getTitle() %></strong> (Thời lượng: <%= movie.getDuration() %> phút)
                        <a href="<%= request.getContextPath() %>/staff/ticket?action=selectShowtime&movieId=<%= movie.getId() %>" class="btn btn-select">
                            Chọn Suất Chiếu →
                        </a>
                    </li>
                <% } %>
            </ul>
        <% } else { %>
            <p class="alert alert-warning">Hiện không có phim nào đang chiếu.</p>
        <% } %>
        
        <div class="footer-actions">
            <a href="<%= request.getContextPath() %>/index.jsp" class="btn btn-secondary">← Về Trang Chủ</a>
        </div>
    </div>
</body>
</html>