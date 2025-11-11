package cinemanagment.dao;

import cinemanagment.model.Showtime;
import java.sql.*;

public class ShowtimeDAO {

    private static final String SELECT_SHOWTIME_BY_ID = 
        "SELECT id, startTime, basePrice, baseProPrice FROM Showtime WHERE id = ?";

    public Showtime getShowtimeById(int showtimeId) {
        Showtime showtime = null;
        
        try (Connection connection = DBConnect.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_SHOWTIME_BY_ID)) {

            preparedStatement.setInt(1, showtimeId);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                showtime = new Showtime();
                showtime.setId(rs.getInt("id"));
                showtime.setStartTime(rs.getString("startTime"));
                showtime.setBasePrice(rs.getInt("basePrice"));
                showtime.setBaseProPrice(rs.getInt("baseProPrice"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching showtime: " + e.getMessage());
            e.printStackTrace();
        }
        return showtime;
    }
    
    // (Cần bổ sung: getShowtimesByMovieId để hiển thị danh sách suất chiếu cho một phim)
}