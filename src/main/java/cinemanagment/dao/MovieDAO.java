package cinemanagment.dao;

import cinemanagment.model.Movie;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO {

    private static final String SELECT_MOVIES_BY_KEYWORD = 
        "SELECT id, title, genre, description, duration, rating FROM Movie WHERE title LIKE ? OR description LIKE ?";

    public List<Movie> getMovies(String keyword) {
        List<Movie> movies = new ArrayList<>();
        String searchPattern = "%" + (keyword != null ? keyword : "") + "%"; 
        
        try (Connection connection = DBConnect.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_MOVIES_BY_KEYWORD)) {

            preparedStatement.setString(1, searchPattern);
            preparedStatement.setString(2, searchPattern);

            System.out.println("Executing query: " + preparedStatement.toString());
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Movie movie = new Movie();
                movie.setId(rs.getInt("id"));
                movie.setTitle(rs.getString("title"));
                movie.setGenre(rs.getString("genre"));
                movie.setDescription(rs.getString("description"));
                movie.setDuration(rs.getInt("duration"));
                movie.setRating(rs.getFloat("rating"));
                movies.add(movie);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching movies: " + e.getMessage());
            e.printStackTrace();
        }
        return movies;
    }
}