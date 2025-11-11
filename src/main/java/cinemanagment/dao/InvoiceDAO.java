package cinemanagment.dao;

import cinemanagment.model.Ticket;
import java.sql.*;
import java.util.List;

public class InvoiceDAO {
    
    private static final String INSERT_INVOICE = 
        "INSERT INTO Invoice (amount, discount, date) VALUES (?, ?, NOW())";
    
    private static final String INSERT_INVOICE_TICKET = 
        "INSERT INTO Invoice_Ticket (invoiceId, ticketId) VALUES (?, ?)"; // Bảng trung gian

    public int createInvoice(List<Ticket> tickets, double totalAmount, double totalDiscount) throws SQLException {
        int invoiceId = -1;
        Connection connection = null;
        
        try {
            connection = DBConnect.getConnection();
            connection.setAutoCommit(false); // Bắt đầu Transaction

            // 1. Chèn vào bảng Invoice
            try (PreparedStatement psInvoice = connection.prepareStatement(INSERT_INVOICE, Statement.RETURN_GENERATED_KEYS)) {
                psInvoice.setDouble(1, totalAmount);
                psInvoice.setDouble(2, totalDiscount);
                psInvoice.executeUpdate();

                ResultSet rs = psInvoice.getGeneratedKeys();
                if (rs.next()) {
                    invoiceId = rs.getInt(1);
                } else {
                    throw new SQLException("Failed to create invoice, no ID obtained.");
                }
            }
            
            // 2. Chèn vào bảng trung gian Invoice_Ticket
            try (PreparedStatement psInvoiceTicket = connection.prepareStatement(INSERT_INVOICE_TICKET)) {
                for (Ticket ticket : tickets) {
                    psInvoiceTicket.setInt(1, invoiceId);
                    psInvoiceTicket.setInt(2, ticket.getId());
                    psInvoiceTicket.addBatch();
                }
                psInvoiceTicket.executeBatch();
            }

            connection.commit(); // Hoàn thành Transaction
        } catch (SQLException e) {
            if (connection != null) connection.rollback();
            System.err.println("Error creating invoice: " + e.getMessage());
            throw e;
        } finally {
            if (connection != null) {
                connection.setAutoCommit(true);
                connection.close();
            }
        }
        return invoiceId;
    }
}