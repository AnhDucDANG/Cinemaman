<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="cinemanagment.model.Showtime" %>
<% 
    Double totalAmount = (Double) session.getAttribute("totalAmount");
    String[] selectedSeatIds = (String[]) session.getAttribute("selectedSeatIds");
    Showtime showtime = (Showtime) session.getAttribute("currentShowtime");
    
    int numberOfTickets = selectedSeatIds != null ? selectedSeatIds.length : 0;
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>POS - 4. Thanh Toán</title>
</head>
<body>
    <div class="container">
        <h1>Bước 4: Thanh Toán</h1>
        
        <h2>Tóm tắt Đơn hàng</h2>
        <table class="summary-table">
            <tr><td>Phim:</td><td><strong><%= showtime.getMovieTitle() %></strong></td></tr>
            <tr><td>Suất Chiếu:</td><td><%= showtime.getStartTime() %></td></tr>
            <tr><td>Số lượng vé:</td><td><%= numberOfTickets %></td></tr>
            <tr><td>Ghế đã chọn:</td><td><%= String.join(", ", selectedSeatIds) %></td></tr>
            <tr class="total-row"><td>TỔNG CỘNG:</td><td><strong style="color: #dc3545; font-size: 1.2em;"><%= String.format("%,.0f VNĐ", totalAmount) %></strong></td></tr>
        </table>
        
        <form action="<%= request.getContextPath() %>/staff/ticket?action=confirm" method="POST">
            <h3>Thông tin Thành viên (Tùy chọn)</h3>
            <label for="memberCode">Mã Thành viên/Email:</label>
            <input type="text" id="memberCode" name="memberCode" placeholder="Nhập mã TV để áp dụng ưu đãi">
            <button type="button" class="btn btn-info">Áp Dụng</button>
            
            <h3 style="margin-top: 20px;">Xác nhận Thanh toán</h3>
            <p>Phương thức thanh toán:</p>
            <input type="radio" id="cash" name="paymentMethod" value="Cash" checked required>
            <label for="cash">Tiền Mặt</label>
            <input type="radio" id="card" name="paymentMethod" value="Card" required>
            <label for="card">Thẻ/Chuyển Khoản</label>
            
            <br/><br/>
            <input type="submit" value="Hoàn tất Giao Dịch & In Vé" class="btn btn-success btn-lg">
        </form>
        
        <div class="footer-actions">
            <a href="<%= request.getContextPath() %>/staff/ticket?action=selectSeat" class="btn btn-danger">← Hủy và Quay lại chọn Ghế</a>
        </div>
    </div>
</body>
</html>