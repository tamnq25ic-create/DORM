package Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import dao.ChiTietHoaDonDAO;
import entity.ChiTietHoaDon;

// Link này phải KHỚP 100% với @GET("api/hoadon/chitiet") bên Android
@WebServlet("/api/hoadon/chitiet") 
public class ChiTietHoaDonServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ChiTietHoaDonDAO dao = new ChiTietHoaDonDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Cấu hình chuẩn JSON và UTF-8 để không bị lỗi font tiếng Việt
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        Gson gson = new Gson();

        try {
            // Lấy maHD từ Android gửi lên
            String maHDStr = request.getParameter("maHD");
            
            if (maHDStr != null && !maHDStr.trim().isEmpty()) {
                int maHD = Integer.parseInt(maHDStr);
                
                // Gọi DAO lấy danh sách
                List<ChiTietHoaDon> list = dao.getByMaHD(maHD);
                
                // === FIX LỖI GSON CIRCULAR REFERENCE ===
                if (list != null) {
                    for (ChiTietHoaDon ct : list) {
                        ct.setHoaDon(null); // Cắt đứt tham chiếu ngược
                    }
                } else {
                    // 🌟 FIX LỖI 1: Nếu DB không có data, phải khởi tạo mảng rỗng [] thay vì để null
                    // Để Android không bị dính lỗi NullPointerException khi bóc tách JSON
                    list = new ArrayList<>();
                }
                
                // Trả về JSON mảng cho Android
                out.print(gson.toJson(list)); 
                
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"error\": \"Thiếu mã hóa đơn (maHD)\"}");
            }
            
        } catch (NumberFormatException e) {
            // 🌟 FIX LỖI 2: Bắt lỗi văng app nếu Android gửi maHD lên là chữ cái hoặc khoảng trắng
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"error\": \"Mã hóa đơn không hợp lệ (Phải là số)\"}");
            
        } catch (Exception e) {
            e.printStackTrace();
            // 🌟 FIX LỖI 3: Khi có Exception, BẮT BUỘC phải trả về định dạng JSON
            // Nếu không in ra chuỗi JSON, Retrofit trên Android sẽ tưởng là HTML và ném lỗi MalformedJsonException
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Lỗi Server: " + e.getMessage() + "\"}");
            
        } finally {
            out.flush();
            out.close();
        }
    }
}