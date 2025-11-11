package cinemanagment.web;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cinemanagment.dao.*;
import cinemanagment.model.*;


@WebServlet("/MemberServlet")
public class MemberServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private MemberDAO memberDAO;

    public void init() {
        memberDAO = new MemberDAO();
    }
    
    // Xử lý hiển thị form đăng ký
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("register".equals(action)) {
            // Chuyển hướng người dùng đến trang form đăng ký
            req.getRequestDispatcher("/views/customer/RegistrationForm.jsp").forward(req, res);
        } else {
            // Quay lại trang chủ nếu không có action
            res.sendRedirect(req.getContextPath() + "/index.jsp");
        }
    }

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
	    res.setContentType("text/html;charset=UTF-8");
	    
		String action = req.getParameter("action");
		
		if ("register".equals(action)) {
            // 1. Thu thập dữ liệu
            String fullname = req.getParameter("fullname");
            String email = req.getParameter("email");
            String phone = req.getParameter("phone");
            String password = req.getParameter("password");
            
            // 2. Khởi tạo Models
            Customer customer = new Customer(fullname, phone, email); // Giả định Customer có constructor này
            customer.setEmail(email); 
            customer.setPhone(phone);
            customer.setName(fullname);
            
            Member member = new Member();
            member.setUsername(email); 
            member.setPassword(password); 
            member.setMembershipLevel(1); // Cấp độ mặc định
            
            try {
                // 3. Gọi DAO để đăng ký (DAO sẽ xử lý Transaction cho cả Customer và Member)
                boolean success = memberDAO.registerNewUser(customer, member);
                
                if (success) {
                    req.setAttribute("message", "Đăng ký thành công! Bạn đã trở thành thành viên CineMan.");
                    req.setAttribute("membershipCode", email); // Dùng email/username làm mã TV tạm thời
                    req.getRequestDispatcher("/views/customer/RegisterSuccess.jsp").forward(req, res);
                } else {
                    req.setAttribute("error", "Đăng ký thất bại không xác định. Vui lòng thử lại.");
                    req.getRequestDispatcher("/views/customer/RegistrationForm.jsp").forward(req, res);
                }
                
            } catch (SQLIntegrityConstraintViolationException e) {
                // Xử lý lỗi trùng lặp (ví dụ: email/phone đã tồn tại)
                req.setAttribute("error", "Đăng ký thất bại! Email hoặc Số điện thoại đã được sử dụng.");
                req.getRequestDispatcher("/views/customer/RegistrationForm.jsp").forward(req, res);
            } catch (SQLException e) {
                // Xử lý lỗi CSDL chung
                req.setAttribute("error", "Đăng ký thất bại do lỗi cơ sở dữ liệu. Vui lòng liên hệ hỗ trợ.");
                e.printStackTrace();
                req.getRequestDispatcher("/views/customer/RegistrationForm.jsp").forward(req, res);
            } catch (Exception e) {
                // Xử lý lỗi hệ thống khác
                req.setAttribute("error", "Đã xảy ra lỗi hệ thống nghiêm trọng.");
                e.printStackTrace();
                req.getRequestDispatcher("/views/customer/RegistrationForm.jsp").forward(req, res);
            }
        }
    }
}