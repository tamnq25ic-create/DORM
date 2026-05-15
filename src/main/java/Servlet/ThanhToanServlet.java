package Servlet;

import dao.HoaDonDAO;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;

@WebServlet("/api/hoadon/thanhtoan") 
public class ThanhToanServlet extends HttpServlet {
    private HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Thiết lập trả về định dạng JSON
        response.setContentType("application/json;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");
        
        int maPhong = -1;
        
        try {
            // 1. Thử lấy maPhong từ Parameter (nếu Android gửi kiểu Form data)
            String maPhongStr = request.getParameter("maPhong");
            
            if (maPhongStr == null || maPhongStr.isEmpty()) {
                // 2. Nếu không có, thử đọc từ Body JSON (nếu Android gửi kiểu JSON)
                BufferedReader reader = request.getReader();
                JsonObject jsonObject = gson.fromJson(reader, JsonObject.class);
                if (jsonObject != null && jsonObject.has("maPhong")) {
                    maPhong = jsonObject.get("maPhong").getAsInt();
                }
            } else {
                maPhong = Integer.parseInt(maPhongStr);
            }

            // 3. Xử lý Logic
            if (maPhong != -1) {
                // Gọi DAO để cập nhật trạng thái hóa đơn
                boolean isSuccess = hoaDonDAO.thanhToanTatCaHoaDonPhong(maPhong); 

                if (isSuccess) {
                    response.setStatus(HttpServletResponse.SC_OK);
                    response.getWriter().print("{\"status\":\"success\", \"message\":\"Đã thu tiền thành công!\"}");
                } else {
                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    response.getWriter().print("{\"status\":\"error\", \"message\":\"Lỗi cập nhật Database!\"}");
                }
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().print("{\"status\":\"error\", \"message\":\"Không nhận được mã phòng!\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().print("{\"status\":\"error\", \"message\":\"Lỗi hệ thống: " + e.getMessage() + "\"}");
        }
    }
}