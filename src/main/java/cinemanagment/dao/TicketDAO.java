package cinemanagment.dao;

import cinemanagment.model.Showtime;
import cinemanagment.model.Ticket;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    
    private static final String INSERT_TICKET = 
        "INSERT INTO Ticket (showtimeId, seatNumber, price, tax, soldDate) VALUES (?, ?, ?, ?, NOW())";

    public List<Ticket> createTickets(Showtime showtime, List<String> seatNumbers, String memberCode) throws SQLException {
        List<Ticket> newTickets = new ArrayList<>();
        // Giả lập logic tính giá:
        double basePrice = showtime.getBasePrice();
        double discountRate = (memberCode != null && !memberCode.isEmpty() && new MemberDAO().isValidMember(memberCode)) ? 0.10 : 0.0;
        double taxRate = 0.10; // 10% VAT

        try (Connection connection = DBConnect.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_TICKET, Statement.RETURN_GENERATED_KEYS)) {

            for (String seatNum : seatNumbers) {
                double finalPriceBeforeTax = basePrice * (1 - discountRate);
                double taxAmount = finalPriceBeforeTax * taxRate;
                double finalPrice = finalPriceBeforeTax + taxAmount;
                
                preparedStatement.setInt(1, showtime.getId());
                preparedStatement.setString(2, seatNum);
                preparedStatement.setDouble(3, finalPriceBeforeTax); // Lưu giá trước thuế
                preparedStatement.setDouble(4, taxAmount);
                preparedStatement.executeUpdate();

                // Lấy ID tự động tăng
                ResultSet rs = preparedStatement.getGeneratedKeys();
                if (rs.next()) {
                    Ticket ticket = new Ticket();
                    ticket.setId(rs.getInt(1));
                    ticket.setPrice(finalPrice); // Giá cuối cùng đã bao gồm thuế
                    // (Bổ sung thêm các thuộc tính khác của Ticket nếu cần)
                    newTickets.add(ticket);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error creating tickets: " + e.getMessage());
            throw e;
        }
        return newTickets;
    }
}