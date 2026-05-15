package Servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.HoaDonDAO;

@WebServlet("/api/hoadon/xacnhan") // Link này sếp tự chỉnh lại cho khớp code sếp nha
public class XacNhanServlet extends HttpServlet {
    
    private HoaDonDAO hoaDonDAO = new HoaDonDAO(); // Khởi tạo DAO

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Android sẽ gửi id (maHD) lên
        String maHDStr = request.getParameter("maHD");
        
        if (maHDStr != null) {
            int maHD = Integer.parseInt(maHDStr);
            
            // Gọi DAO để update Database
            boolean isSuccess = hoaDonDAO.xacNhanThanhToan(maHD);
            
            if (isSuccess) {
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write("Thanh cong"); // Báo về Android
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("Loi cap nhat");
            }
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Thieu maHD");
        }
    }
}
