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
import dao.KhachThueDAO;
import entity.KhachThue;

// THÊM "/api/khachthue/add" ĐỂ CÓ CHỖ CHO ANDROID GỌI LÊN THÊM KHÁCH
@WebServlet(urlPatterns = {"/api/khachthue/profile", "/api/khachthue/add"}) 
public class KhachThueServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private KhachThueDAO khachThueDAO = new KhachThueDAO();

    // ===============================================
    // HÀM CŨ: LẤY THÔNG TIN KHÁCH BẰNG GET
    // ===============================================
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setCharacterEncoding("UTF-8"); 
        response.setContentType("application/json;charset=UTF-8");
        
        PrintWriter out = response.getWriter();
        Gson gson = new Gson();

        try {
            String maTKStr = request.getParameter("maTK");
            if (maTKStr != null) {
                int maTK = Integer.parseInt(maTKStr);
                KhachThue khach = khachThueDAO.getByMaTK(maTK); 

                if (khach != null) {
                    out.print(gson.toJson(khach));
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                }
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
        out.flush();
    }

    // ===============================================
    // HÀM MỚI TẠO: HỨNG JSON TỪ ANDROID ĐỂ THÊM KHÁCH
    // ===============================================
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setCharacterEncoding("UTF-8"); 
        response.setContentType("application/json;charset=UTF-8");
        
        PrintWriter out = response.getWriter();
        Gson gson = new Gson();

        try {
            // 1. Đọc cục JSON mà Android ném lên (Body)
            BufferedReader reader = request.getReader();
            KhachThue khachMoi = gson.fromJson(reader, KhachThue.class);

            // 2. Gọi hàm DAO siêu xịn nãy tui viết cho sếp để lưu vào Database
            boolean isSuccess = khachThueDAO.addKhachThue(khachMoi);

            // 3. Trả lời kết quả về cho cái Toast bên Android
            if (isSuccess) {
                response.setStatus(HttpServletResponse.SC_OK); // Mã 200: Ngon lành
                out.print("{\"message\": \"Thêm khách thuê thành công!\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // Lỗi 500
                out.print("{\"message\": \"Lỗi khi lưu vào Database!\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // Lỗi 400
            out.print("{\"message\": \"Dữ liệu gửi lên bị sai định dạng!\"}");
        }
        out.flush();
    }
}