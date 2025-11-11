package cinemanagment.web;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import cinemanagment.dao.MemberDAO;
import cinemanagment.model.Customer;
import cinemanagment.model.Member;

import cinemanagment.dao.*;
import cinemanagment.model.*;


@WebServlet("/MemberServlet")
public class MemberServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MemberDAO memberDAO;
    // Đã loại bỏ: private CustomerDAO customerDAO;

    public void init() {
        memberDAO = new MemberDAO();
        // Đã loại bỏ: customerDAO = new CustomerDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "login";
        }

        try {
            switch (action) {
                case "login":
                    handleLogin(request, response);
                    break;
                case "register":
                    handleRegister(request, response);
                    break;
                case "logout":
                    handleLogout(request, response);
                    break;
                default:
                    response.sendRedirect("index.jsp");
            }
        } catch (SQLException e) {
            throw new ServletException("Lỗi Cơ sở dữ liệu: " + e.getMessage(), e);
        }
    }
    
    private void handleLogin(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // ⚠️ GIẢ ĐỊNH: Phương thức validateLogin trong MemberDAO đã được sửa 
        // để trả về đối tượng Member, trong đó thuộc tính 'role' đã được set.
        Member member = memberDAO.validateLogin(username, password);

        if (member != null) {
            // Lỗi đã được loại bỏ: Customer customer = customerDAO.getCustomerByMemberId(member.getId());
            // Lỗi đã được loại bỏ: String role = customer.getRole(); 
            
            // Lấy vai trò (role) trực tiếp từ đối tượng Member (hoặc một phương thức mới trong MemberDAO)
            String role = member.getRole(); // Cần đảm bảo Member Model có getRole()

            // Đăng nhập thành công: Lưu thông tin vào Session
            HttpSession session = request.getSession();
            session.setAttribute("currentUser", member);
            session.setAttribute("userRole", role);     
            
            response.sendRedirect(request.getContextPath() + "/index.jsp"); 
            
        } else {
            request.setAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng.");
            request.getRequestDispatcher("/view/auth/Login.jsp").forward(request, response);
        }
    }

    private void handleRegister(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        
        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");

        Customer customer = new Customer();
        customer.setName(fullname);
        customer.setPhone(phone);
        customer.setEmail(email);
        customer.setRole("Customer"); // Mặc định là vai trò khách hàng

        Member member = new Member();
        member.setUsername(email); 
        member.setPassword(password); 
//        member.setMembershipLevel("Basic");
//        member.setRole("Customer"); // Đảm bảo Member cũng có role để khớp logic

        try {
            boolean success = memberDAO.registerNewUser(customer, member);
            
            if (success) {
                request.setAttribute("message", "Đăng ký thành công! Bạn đã trở thành thành viên CineMan.");
                request.setAttribute("membershipCode", email);
                
                request.getRequestDispatcher("/view/auth/RegisterSuccess.jsp").forward(request, response); 
                
            } else {
                request.setAttribute("error", "Đăng ký thất bại không xác định. Vui lòng thử lại.");
                request.getRequestDispatcher("/view/auth/RegistrationForm.jsp").forward(request, response);
            }
            
        } catch (SQLIntegrityConstraintViolationException e) {
            request.setAttribute("error", "Email hoặc Số điện thoại đã được đăng ký. Vui lòng sử dụng tài khoản khác.");
            request.getRequestDispatcher("/view/auth/RegistrationForm.jsp").forward(request, response);
        }
    }

    private void handleLogout(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        
        response.sendRedirect(request.getContextPath() + "/index.jsp"); 
    }
}