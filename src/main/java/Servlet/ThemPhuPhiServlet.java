package Servlet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.JsonObject; // Import thêm cái này để đọc JSON cho an toàn
import dao.ChiTietHoaDonDAO;
import dao.HoaDonDAO;

@WebServlet("/chitiethoadon/them") 
public class ThemPhuPhiServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private ChiTietHoaDonDAO chiTietDAO = new ChiTietHoaDonDAO();
    private HoaDonDAO hoaDonDAO = new HoaDonDAO(); // Khởi tạo HoaDonDAO để gọi hàm tính tiền

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            // 1. Gom cục JSON Android ném sang
            BufferedReader reader = request.getReader();
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            String jsonInput = sb.toString();

            // 2. Dùng JsonObject bóc tách chính xác từng biến (Tránh lỗi do cấu trúc Entity)
            Gson gson = new Gson();
            JsonObject jsonObject = gson.fromJson(jsonInput, JsonObject.class);
            
            int maHD = jsonObject.get("maHD").getAsInt();
            String loaiKhoanThu = jsonObject.get("loaiKhoanThu").getAsString();
            double thanhTien = jsonObject.get("thanhTien").getAsDouble();

            // 3. THỰC THI LOGIC 1: Lưu dòng phụ phí vào bảng ChiTietHoaDon
            boolean isSaved = chiTietDAO.themPhuPhi(maHD, loaiKhoanThu, thanhTien);

            if (isSaved) {
                // 4. THỰC THI LOGIC 2: Gọi hàm tính toán lại TỔNG TIỀN (Giá phòng + Tổng các loại chi phí)
                boolean isUpdated = hoaDonDAO.capNhatTongTienChuan(maHD);

                if (isUpdated) {
                    // Thành công trọn vẹn cả 2 bước
                    response.setStatus(HttpServletResponse.SC_OK);
                    out.print("{\"status\":\"success\", \"message\":\"Đã thêm phụ phí và cập nhật tổng tiền!\"}");
                } else {
                    // Lưu phụ phí được nhưng lỗi cộng tiền
                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    out.print("{\"status\":\"error\", \"message\":\"Lưu phụ phí thành công nhưng lỗi cập nhật tổng tiền!\"}");
                }
            } else {
                // Lỗi ngay từ bước lưu phụ phí
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                out.print("{\"status\":\"error\", \"message\":\"Lỗi khi lưu phụ phí vào Database!\"}");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"status\":\"error\", \"message\":\"Dữ liệu gửi lên bị lỗi!\"}");
        } finally {
            out.flush();
            out.close();
        }
    }
}