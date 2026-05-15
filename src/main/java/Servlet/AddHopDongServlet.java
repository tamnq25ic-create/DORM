package Servlet; // Sếp đổi lại package cho đúng

import com.google.gson.Gson;
import dao.HopDongDAO;
import entity.HopDong;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;

// Link này phải khớp 100% với Call<Void> addHopDong(@Body HopDong hopDong) bên Android
@WebServlet("/api/hopdong/add")
public class AddHopDongServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Cấu hình UTF-8 để không bị lỗi font tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=UTF-8");

        try {
            // 1. Đọc cục dữ liệu JSON mà Android gửi lên
            BufferedReader reader = request.getReader();
            Gson gson = new Gson();
            
            // 2. Thần chú biến JSON thành Object HopDong (nó sẽ tự map cả object lồng KhachThue, Phong luôn)
            HopDong hopDongMoi = gson.fromJson(reader, HopDong.class);

            // 3. Gọi DAO để lưu vào Database
            HopDongDAO dao = new HopDongDAO();
            boolean isSuccess = dao.insertHopDong(hopDongMoi);

            // 4. Trả kết quả về cho Android
            if (isSuccess) {
                response.setStatus(HttpServletResponse.SC_OK); // Code 200 - Thành công
                response.getWriter().write("{\"message\": \"Tạo hợp đồng thành công!\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // Code 500 - Lỗi server
                response.getWriter().write("{\"message\": \"Lỗi khi lưu vào Database!\"}");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // Code 400 - Dữ liệu gửi lên tào lao
            response.getWriter().write("{\"message\": \"Lỗi đọc dữ liệu: " + e.getMessage() + "\"}");
        }
    }
}