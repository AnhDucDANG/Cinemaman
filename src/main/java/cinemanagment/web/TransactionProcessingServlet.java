package cinemanagment.web;

import cinemanagment.dao.TicketDAO;
import cinemanagment.dao.InvoiceDAO;
import cinemanagment.dao.PaymentDAO;
import cinemanagment.dao.SeatDAO;
import cinemanagment.model.Showtime;
import cinemanagment.model.Ticket;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/staff/transaction")
public class TransactionProcessingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private TicketDAO ticketDAO;
    private InvoiceDAO invoiceDAO;
    private PaymentDAO paymentDAO;
    private SeatDAO seatDAO;

    public void init() {
        ticketDAO = new TicketDAO();
        invoiceDAO = new InvoiceDAO();
        paymentDAO = new PaymentDAO();
        seatDAO = new SeatDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Hiển thị giao diện thanh toán (Bước 5)
        request.getRequestDispatcher("/views/staff/PaymentView.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        
        // Lấy thông tin giao dịch từ Session
        Showtime showtime = (Showtime) session.getAttribute("currentShowtime");
        List<String> selectedSeats = (List<String>) session.getAttribute("selectedSeats");
        String memberCode = (String) session.getAttribute("memberCode");
        Double totalAmount = (Double) session.getAttribute("totalAmount");
        String paymentMethod = request.getParameter("paymentMethod"); // Lấy từ form PaymentView.jsp
        
        // Kiểm tra dữ liệu cần thiết
        if (showtime == null || selectedSeats == null || totalAmount == null) {
            request.setAttribute("error", "Lỗi dữ liệu giao dịch. Vui lòng thử lại.");
            response.sendRedirect(request.getContextPath() + "/staff/movie");
            return;
        }

        try {
            // --- Bắt đầu quá trình Ghi nhận Giao dịch (Transaction) ---
            
            // 1. Tạo vé và cập nhật ghế (có thể cần dùng Transaction CSDL)
            List<Ticket> newTickets = ticketDAO.createTickets(showtime, selectedSeats, memberCode);
            seatDAO.reserveSeats(showtime.getId(), selectedSeats);

            // 2. Tạo hóa đơn
            int invoiceId = invoiceDAO.createInvoice(newTickets, totalAmount);
            
            // 3. Ghi nhận thanh toán
            paymentDAO.recordPayment(invoiceId, paymentMethod, totalAmount);

            // --- Kết thúc Giao dịch ---
            
            // Dọn dẹp Session
            session.removeAttribute("currentShowtime");
            session.removeAttribute("selectedSeats");
            session.removeAttribute("memberCode");
            session.removeAttribute("totalAmount");
            session.removeAttribute("isMember");

            // Chuyển hướng đến trang in hóa đơn/vé (Bước 6)
            response.sendRedirect(request.getContextPath() + "/staff/invoice?id=" + invoiceId); 

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Giao dịch thất bại: " + e.getMessage());
            doGet(request, response); 
        }
    }
}