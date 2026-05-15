package Servlet;

import java.io.BufferedReader;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;

import dao.PhongDAO;
// Nhớ import class Phong (Model) vào đây nhé sếp
import entity.Phong; 

@WebServlet("/api/phong/add") // ĐÂY LÀ ĐƯỜNG DẪN ĐỂ ANDROID GỌI LÊN NÈ
public class AddPhongServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Cấu hình tiếng Việt có dấu
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            // 2. Đọc cục dữ liệu JSON của PHÒNG mà app Android ném lên
            BufferedReader reader = request.getReader();
            Gson gson = new Gson();
            
            // 3. Dịch cục JSON đó thành Object Phong
            Phong phongMoi = gson.fromJson(reader, Phong.class);

            // 4. Gọi DAO để lưu Phòng xuống SQL Server
            PhongDAO phongDAO = new PhongDAO();
            boolean isSuccess = phongDAO.themPhong(phongMoi); // Đổi chữ save thành themPhong

            if (isSuccess) {
                response.setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write("{\"message\": \"Thêm phòng thành công!\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("{\"error\": \"Lỗi khi lưu vào Database!\"}");
            }

            // Trả về trạng thái thành công cho Android
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write("{\"message\": \"Thêm phòng thành công!\"}");

        } catch (Exception e) {
            e.printStackTrace();
            // Lỗi thì báo 500
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\": \"Lỗi server khi thêm phòng!\"}");
        }
    }
}