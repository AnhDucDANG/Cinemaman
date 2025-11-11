// File: src/cinemanagment/web/LoginServlet.java

package cinemanagment.web;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import cinemanagment.dao.MemberDAO;
import cinemanagment.model.Member;
// import cinemanagment.util.HashUtil; // Giả định có lớp này để kiểm tra hash

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MemberDAO memberDAO;

    public void init() {
        memberDAO = new MemberDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            // Lấy thông tin thành viên/người dùng (Giả sử MemberDAO có thể trả về cả nhân viên nếu dùng chung bảng)
            Member member = memberDAO.getMemberByUsername(username);

            if (member != null) {
                // Tạm thời: Kiểm tra mật khẩu thô (Thay thế bằng Hash khi triển khai thực tế)
                if (password.equals(member.getPassword())) {
                    
                    // --- ĐĂNG NHẬP THÀNH CÔNG ---
                    
                    HttpSession session = request.getSession();
                    session.setAttribute("currentUser", member);
                    session.setAttribute("isLoggedIn", true);
                    
                    // ⚠️ LOGIC PHÂN QUYỀN (Điều hướng theo Vai trò)
                    // Vì lớp Member không có thuộc tính role, ta phải giả định hoặc mở rộng MemberDAO 
                    
                    String userRole = getUserRole(username); // Giả định có hàm lấy vai trò
                    session.setAttribute("userRole", userRole);
                    
                    String redirectURL;

                    switch (userRole) {
                        case "Manager":
                            // Trang thống kê, quản lý phim/phòng chiếu
                            redirectURL = "/views/manager/manager_home.jsp"; 
                            break;
                        case "SalesStaff":
                            // Trang bán vé tại quầy (POS)
                            redirectURL = "/staff/movie"; // Chuyển đến MovieSelectionServlet
                            break;
                        case "Customer":
                            // Trang cá nhân, mua vé trực tuyến
                            redirectURL = "/views/customer/customer_home.jsp";
                            break;
                        default:
                            redirectURL = "/index.jsp";
                            break;
                    }
                    
                    response.sendRedirect(request.getContextPath() + redirectURL); 
                    return;

                } else {
                    // Mật khẩu không khớp
                    request.setAttribute("error", "Mật khẩu không chính xác.");
                }
            } else {
                // Tên đăng nhập không tồn tại
                request.setAttribute("error", "Tên đăng nhập không tồn tại.");
            }

        }  catch (RuntimeException e) { 
            // Xử lý các lỗi Runtime khác (như NullPointer, NumberFormat,...)
            request.setAttribute("error", "Lỗi xử lý hệ thống.");
            e.printStackTrace();
            
        }

        // Đăng nhập thất bại, forward lại trang Login
        request.getRequestDispatcher("/views/common/Login.jsp").forward(request, response);
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Hiển thị trang login
        request.getRequestDispatcher("/views/common/Login.jsp").forward(request, response);
    }
    
    /**
     * Phương thức GIẢ ĐỊNH: Lấy vai trò của người dùng từ CSDL.
     * Cần được thay thế bằng logic truy vấn CSDL thực tế trong DAO.
     */
    private String getUserRole(String username) {
        // Đây chỉ là logic giả định cho mục đích phát triển.
        if (username.toLowerCase().contains("manager")) {
            return "Manager";
        } else if (username.toLowerCase().contains("staff") || username.toLowerCase().contains("sales")) {
            return "SalesStaff";
        } else {
            return "Customer";
        }
    }
}