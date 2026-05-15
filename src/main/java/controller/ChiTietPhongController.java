package controller;

import dao.PhongDAO;
import entity.Phong;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/chi-tiet")
public class ChiTietPhongController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Hứng ID truyền lên từ nút "Xem chi tiết" ngoài trang chủ
        String idRaw = request.getParameter("id");
        
        if (idRaw != null && !idRaw.trim().isEmpty()) {
            try {
                // Ép thành số nguyên (vì maPhong trong Entity của bạn là kiểu int)
                int maPhong = Integer.parseInt(idRaw);
                
                PhongDAO dao = new PhongDAO();
                // Bốc đúng cái phòng đó từ Database lên
                Phong p = dao.getPhongById(maPhong);
                
                if(p != null) {
                    // Đẩy dữ liệu qua bên JSP với tên biến là "phong"
                    request.setAttribute("phong", p);
                    // Mở trang JSP (Nhớ kiểm tra đúng tên file JSP của bạn)
                    request.getRequestDispatcher("/chitiet.jsp").forward(request, response);
                } else {
                    response.sendRedirect("trang-chu");
                }
                
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("trang-chu");
            }
        } else {
            response.sendRedirect("trang-chu");
        }
    }
}