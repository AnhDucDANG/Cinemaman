package cinemanagment.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnect {
	private static String jdbcURL = "jdbc:mysql://localhost:3306/cinema?useSSL=false&serverTimezone=UTC";
	private static String jdbcUsername = "root";
	private static String jdbcPassword = "123456";
    
	public static Connection getConnection() throws SQLException {
    	Connection connection = null;
    	
        // Tên Driver Class hiện đại cho Connector/J 8.0+
        final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver"; 

    	try {
            // SỬA LỖI 3: Sử dụng Driver Class hiện đại
			Class.forName(DRIVER_CLASS); 
            
            // Lệnh kết nối có thể ném ra SQLException
			connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
		} catch (ClassNotFoundException e) {
            // Lỗi khi không tìm thấy Driver (File JAR)
            System.err.println("Lỗi: Không tìm thấy MySQL JDBC Driver. Vui lòng kiểm tra file JAR.");
            e.printStackTrace();
            // Ném ra SQLException để DAO và Servlet có thể xử lý lỗi
            throw new SQLException("Database driver not found or installed incorrectly.", e);
        }
        
        // ⚠️ SỬA LỖI 2: Nếu DriverManager.getConnection() thất bại (ví dụ: mật khẩu sai), 
        // nó sẽ ném SQLException và không cần khối catch riêng vì phương thức đã khai báo throws.
        
    	return connection;
    }
}
