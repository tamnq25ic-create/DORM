package Servlet;

import com.google.gson.Gson;
import dao.PhongDAO;
import entity.Phong;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/phong/all")
public class DanhSachPhongServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Tránh lỗi font tiếng Việt
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            PhongDAO dao = new PhongDAO();
            // Hàm getAll() này sếp xem trong PhongDAO của sếp tên gì thì đổi lại cho khớp nha
            List<Phong> list = dao.layDanhSachPhong(); 

            // Ép mảng List thành chuỗi JSON ném về cho Android
            String json = new Gson().toJson(list);
            response.getWriter().write(json);
            
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\": \"Lỗi Server: " + e.getMessage() + "\"}");
        }
    }
}