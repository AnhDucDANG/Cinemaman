package cinemanagment.dao;

import java.sql.*;

public class PaymentDAO {

    private static final String INSERT_PAYMENT = 
        "INSERT INTO Payment (invoiceId, method, amount, status) VALUES (?, ?, ?, 'Completed')";

    public boolean recordPayment(int invoiceId, String method, double amount) throws SQLException {
        try (Connection connection = DBConnect.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_PAYMENT)) {

            preparedStatement.setInt(1, invoiceId);
            preparedStatement.setString(2, method);
            preparedStatement.setDouble(3, amount);
            
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error recording payment: " + e.getMessage());
            throw e; 
        }
    }
}