<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, cinemanagment.model.Seat, cinemanagment.model.Showtime" %>
<% 
    List<Seat> seats = (List<Seat>) request.getAttribute("availableSeats"); 
    Showtime showtime = (Showtime) session.getAttribute("currentShowtime");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>POS - 3. Chọn Ghế</title>
    <style>
        .screen { background-color: #333; color: white; padding: 10px; margin-bottom: 20px; text-align: center; border-radius: 5px; }
        .seat-map { display: flex; flex-wrap: wrap; justify-content: center; width: 600px; margin: 0 auto; }
        .seat-label { 
            display: inline-block; 
            margin: 5px; 
            padding: 8px 12px; 
            border: 1px solid #ccc; 
            border-radius: 4px; 
            cursor: pointer; 
            transition: all 0.2s;
            background-color: #e9ecef;
        }
        .seat-label input[type="checkbox"] { display: none; }
        .seat-label input[type="checkbox"]:checked + span { background-color: #28a745; color: white; border-color: #1e7e34; }
    </style>
</head>
<body>
    <div class="container">
        <h1>Bước 3: Chọn Ghế</h1>
        <% if (showtime != null) { %>
            <p><strong>Phim:</strong> <%= showtime.getMovieTitle() %> | 
               <strong>Giờ:</strong> <%= showtime.getStartTime() %> | 
               <strong>Phòng:</strong> <%= showtime.getRoomId() %></p>
        <% } %>
        
        <form action="<%= request.getContextPath() %>/staff/ticket?action=payment" method="POST">
            
            <div class="screen">MÀN HÌNH CHIẾU</div>
            
            <h2>Ghế Khả Dụng:</h2>
            
            <% if (seats != null && !seats.isEmpty()) { %>
                <div class="seat-map">
                    <% for (Seat seat : seats) { %>
                        <label class="seat-label">
                            <input type="checkbox" name="seatId" value="<%= seat.getId() %>">
                            <span><%= seat.getName() %></span> 
                        </label>
                    <% } %>
                </div>
                <br/><br/>
                <input type="submit" value="Tiếp tục Thanh Toán →" class="btn btn-main">
            <% } else { %>
                <p class="alert alert-danger">Rất tiếc, suất chiếu đã kín chỗ hoặc không có ghế khả dụng.</p>
            <% } %>
        </form>
        
        <div class="footer-actions">
            <a href="<%= request.getContextPath() %>/staff/ticket?action=selectShowtime&movieId=<%= showtime.getMovieId() %>" class="btn btn-secondary">← Quay lại chọn Suất Chiếu</a>
        </div>
    </div>
</body>
</html>