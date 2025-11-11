
package cinemanagment.web;

import cinemanagment.dao.MovieDAO;
import cinemanagment.dao.ShowtimeDAO;
import cinemanagment.model.Movie;
import cinemanagment.model.Showtime;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/staff/movie")
public class MovieSelectionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MovieDAO movieDAO;
    private ShowtimeDAO showtimeDAO;

    public void init() {
        // Khởi tạo DAOs
        movieDAO = new MovieDAO(); 
        showtimeDAO = new ShowtimeDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Mặc định: Hiển thị trang chọn phim
        request.getRequestDispatcher("/views/staff/MovieSelectionView.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("search".equals(action)) {
            // Xử lý tìm kiếm phim (Bước 1)
            String keyword = request.getParameter("movieKeyword");
            List<Movie> movies = movieDAO.getMovies(keyword); // Gọi DAO tìm phim
            
            request.setAttribute("movieList", movies);
            request.setAttribute("searchKeyword", keyword);
            
            // Chuyển hướng đến trang hiển thị kết quả tìm kiếm/chọn suất chiếu
            request.getRequestDispatcher("/views/staff/MovieSelectionView.jsp").forward(request, response);
            
        } else if ("selectShowtime".equals(action)) {
            // Xử lý chọn suất chiếu (Bước 2)
            try {
                int showtimeId = Integer.parseInt(request.getParameter("showtimeId"));
                Showtime selectedShowtime = showtimeDAO.getShowtimeById(showtimeId); // Lấy chi tiết suất chiếu
                
                if (selectedShowtime != null) {
                    HttpSession session = request.getSession();
                    // Lưu suất chiếu vào Session để các bước sau sử dụng
                    session.setAttribute("currentShowtime", selectedShowtime); 
                    
                    // Chuyển sang bước chọn ghế
                    response.sendRedirect(request.getContextPath() + "/staff/seat");
                } else {
                    request.setAttribute("error", "Không tìm thấy suất chiếu.");
                    doGet(request, response);
                }
            } catch (NumberFormatException e) {
                request.setAttribute("error", "ID suất chiếu không hợp lệ.");
                doGet(request, response);
            }
        } else {
             doGet(request, response);
        }
    }
}