package cinemanagment.dao;

import cinemanagment.model.Seat;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeatDAO {

    // Giả định: SeatStatus lưu trạng thái ghế (booked/available) cho từng Showtime
    private static final String SELECT_SEATS_FOR_SHOWTIME = 
        "SELECT s.seatId, s.seatNumber, s.type, ss.isAvailable " +
        "FROM Seat s JOIN SeatStatus ss ON s.seatId = ss.seatId " +
        "WHERE ss.showtimeId = ?";
        
    private static final String UPDATE_SEAT_STATUS = 
        "UPDATE SeatStatus SET isAvailable = FALSE WHERE showtimeId = ? AND seatNumber = ?";

    public List<Seat> getAvailableSeats(int showtimeId) {
        List<Seat> seats = new ArrayList<>();
        
        try (Connection connection = DBConnect.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_SEATS_FOR_SHOWTIME)) {

            preparedStatement.setInt(1, showtimeId);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Seat seat = new Seat();
                seat.setSeatId(rs.getInt("seatId"));
                seat.setSeatNumber(rs.getString("seatNumber"));
                seat.setType(rs.getString("type"));
                seat.setAvailable(rs.getBoolean("isAvailable"));
                seats.add(seat);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching seats: " + e.getMessage());
            e.printStackTrace();
        }
        return seats;
    }

    public void reserveSeats(int showtimeId, List<String> seatNumbers) throws SQLException {
        // Sử dụng Connection và PreparedStatement bên ngoài khối try-with-resources để quản lý Transaction
        Connection connection = null;
        try {
            connection = DBConnect.getConnection();
            connection.setAutoCommit(false); // Bắt đầu Transaction
            
            try (PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_SEAT_STATUS)) {
                for (String seatNum : seatNumbers) {
                    preparedStatement.setInt(1, showtimeId);
                    preparedStatement.setString(2, seatNum);
                    preparedStatement.addBatch(); // Thêm lệnh vào Batch
                }
                preparedStatement.executeBatch(); // Thực thi tất cả các lệnh
            }
            connection.commit(); // Hoàn thành Transaction
        } catch (SQLException e) {
            if (connection != null) {
                try {
                    connection.rollback(); // Hoàn tác nếu có lỗi
                } catch (SQLException rollbackErr) {
                    rollbackErr.printStackTrace();
                }
            }
            System.err.println("Error reserving seats: " + e.getMessage());
            throw e; // Ném lại ngoại lệ để TransactionProcessingServlet xử lý
        } finally {
            if (connection != null) {
                connection.setAutoCommit(true);
                connection.close();
            }
        }
    }
}