package cinemanagment.dao;


import cinemanagment.model.Customer;
import cinemanagment.model.Member;
import java.sql.*;

public class MemberDAO {
    
//     Kiểm tra thẻ thành viên: Giả định MembershipCard có trường memberCode/username
	    private static final String CHECK_MEMBER_VALIDITY = 
	        "SELECT m.username, mc.expiryDate, mc.status FROM Member m JOIN MembershipCard mc ON m.id = mc.memberId WHERE m.username = ? AND mc.status = TRUE AND mc.expiryDate > NOW()";
	    
	    private static final String SELECT_MEMBER_BY_USERNAME = 
	        "SELECT username, password, membershipLevel FROM Member WHERE username = ?";
	private static final String INSERT_CUSTOMER_SQL = 
	        "INSERT INTO Customer (name, email, phone) VALUES (?, ?, ?)";
	        
	    // Giả định Member liên kết với Customer qua một trường (vd: customerId) 
	    // nhưng ở đây ta dùng username/email làm khóa chính cho Member
	    private static final String INSERT_MEMBER_SQL = 
	        "INSERT INTO Member (username, password, membershipLevel) VALUES (?, ?, ?)";
	    public boolean registerNewUser(Customer customer, Member member) 
	            throws SQLException, SQLIntegrityConstraintViolationException {
	            
	            Connection connection = null;
	            boolean success = false;
	            
	            try {
	                connection = DBConnect.getConnection();
	                connection.setAutoCommit(false); // Bắt đầu Transaction
	                
	                // 1. Chèn vào bảng Customer
	                try (PreparedStatement psCustomer = connection.prepareStatement(INSERT_CUSTOMER_SQL)) {
	                    psCustomer.setString(1, customer.getName());
	                    psCustomer.setString(2, customer.getEmail());
	                    psCustomer.setString(3, customer.getPhone());
	                    
	                    int rowsCustomer = psCustomer.executeUpdate();
	                    if (rowsCustomer == 0) throw new SQLException("Failed to insert customer.");
	                }
	                
	                // 2. Chèn vào bảng Member
	                try (PreparedStatement psMember = connection.prepareStatement(INSERT_MEMBER_SQL)) {
	                    psMember.setString(1, member.getUsername()); 
	                    psMember.setString(2, member.getPassword()); 
	                    psMember.setInt(3, member.getMembershipLevel());
	                    
	                    int rowsMember = psMember.executeUpdate();
	                    if (rowsMember == 0) throw new SQLException("Failed to insert member.");
	                }
	                
	                connection.commit(); // Hoàn thành Transaction
	                success = true;
	                
	            } catch (SQLIntegrityConstraintViolationException e) {
	                if (connection != null) connection.rollback();
	                throw e; 
	            } catch (SQLException e) {
	                if (connection != null) connection.rollback();
	                throw e;
	            } finally {
	                if (connection != null) {
	                    connection.setAutoCommit(true);
	                    connection.close();
	                }
	            }
	            return success;
	        }
	    
    public boolean isValidMember(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        
        try (Connection connection = DBConnect.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(CHECK_MEMBER_VALIDITY)) {

            preparedStatement.setString(1, username);
            ResultSet rs = preparedStatement.executeQuery();

            // Nếu tìm thấy và thỏa mãn điều kiện WHERE (active, chưa hết hạn), trả về true
            return rs.next(); 
            
        } catch (SQLException e) {
            System.err.println("Error checking member validity: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public Member getMemberByUsername(String username) {
        Member member = null;
        if (username == null) {
            return null;
        }
        
        try (Connection connection = DBConnect.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_MEMBER_BY_USERNAME)) {

            preparedStatement.setString(1, username);
            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                member = new Member();
                member.setUsername(rs.getString("username"));
                member.setPassword(rs.getString("password"));
                member.setMembershipLevel(rs.getInt("membershipLevel"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching member: " + e.getMessage());
            e.printStackTrace();
        }
        return member;
    }
    
    public Member validateLogin(String username, String password) throws SQLException {
        Member member = null;
        
        try (Connection connection = DBConnect.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(LOGIN_SQL)) {
            
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password); 

            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    member = new Member();
                    member.setId(rs.getInt("id"));
                    member.setUsername(rs.getString("username"));
                    member.setMembershipLevel(rs.getString("membershipLevel"));
                    
                    // Lấy vai trò (role) từ kết quả JOIN với bảng Customer
                    member.setRole(rs.getString("role")); 
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi CSDL khi xác thực đăng nhập: " + e.getMessage());
            throw e;
        }
        return member;
    }
}