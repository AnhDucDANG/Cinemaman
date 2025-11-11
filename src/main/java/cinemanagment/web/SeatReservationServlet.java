package cinemanagment.web;

import cinemanagment.dao.SeatDAO;
import cinemanagment.dao.MemberDAO; // Giả sử có MemberDAO để kiểm tra thẻ thành viên
import cinemanagment.model.Seat;
import cinemanagment.model.Showtime;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/staff/seat")
public class SeatReservationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private SeatDAO seatDAO;
    private MemberDAO memberDAO; 

    public void init() {
        seatDAO = new SeatDAO();
        memberDAO = new MemberDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Showtime showtime = (Showtime) session.getAttribute("currentShowtime");

        if (showtime == null) {
            // Nếu chưa có suất chiếu, quay lại bước chọn phim
            response.sendRedirect(request.getContextPath() + "/staff/movie");
            return;
        }

        // Lấy thông tin ghế cho suất chiếu (Bước 3)
        List<Seat> availableSeats = seatDAO.getAvailableSeats(showtime.getId());
        
        request.setAttribute("seatMap", availableSeats);
        // Chuyển đến trang chọn ghế
        request.getRequestDispatcher("/views/staff/SeatSelectionView.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String action = request.getParameter("action");

        if ("confirm".equals(action)) {
            // Xử lý xác nhận ghế và thông tin TV (Bước 4)
            String[] selectedSeats = request.getParameterValues("selectedSeats");
            String memberCode = request.getParameter("memberCode");
            
            if (selectedSeats == null || selectedSeats.length == 0) {
                request.setAttribute("error", "Vui lòng chọn ít nhất một ghế.");
                doGet(request, response);
                return;
            }
            
            // Xử lý logic kiểm tra thẻ thành viên và tính toán giá
            double totalAmount = calculatePrice(selectedSeats.length, memberCode); 
            boolean isMember = (memberCode != null && !memberCode.isEmpty()) && memberDAO.isValidMember(memberCode);

            // Lưu thông tin cần thiết vào Session cho bước thanh toán
            session.setAttribute("selectedSeats", Arrays.asList(selectedSeats));
            session.setAttribute("memberCode", memberCode);
            session.setAttribute("totalAmount", totalAmount);
            session.setAttribute("isMember", isMember);

            // Chuyển đến trang xác nhận cuối cùng trước khi thanh toán
            request.getRequestDispatcher("/views/staff/ConfirmTicketView.jsp").forward(request, response);

        } else if ("proceedToPayment".equals(action)) {
             // Chuyển sang bước thanh toán
             response.sendRedirect(request.getContextPath() + "/staff/transaction");
        } else {
            doGet(request, response);
        }
    }
    
    // Hàm giả lập tính giá vé
    private double calculatePrice(int seatCount, String memberCode) {
        final double BASE_PRICE = 100.0;
        final double DISCOUNT_RATE = 0.10;
        double price = seatCount * BASE_PRICE;
        
        // Giả lập áp dụng chiết khấu
        if (memberCode != null && !memberCode.isEmpty() && memberDAO.isValidMember(memberCode)) {
            price = price * (1 - DISCOUNT_RATE);
        }
        return price;
    }
}