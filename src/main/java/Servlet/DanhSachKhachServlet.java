package Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import dao.KhachThueDAO;
import entity.KhachThue;

// Cái đuôi link mới của sếp đây: api/khachthue/all
@WebServlet("/api/khachthue/all") 
public class DanhSachKhachServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private KhachThueDAO khachThueDAO = new KhachThueDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        // Chống lỗi font chữ
        response.setCharacterEncoding("UTF-8"); 
        response.setContentType("application/json;charset=UTF-8");
        
        PrintWriter out = response.getWriter();
        Gson gson = new Gson();

        try {
            // Sếp kiểm tra xem trong KhachThueDAO đã có hàm getAll() chưa nhé.
            // Nếu chưa có thì phải viết 1 hàm SELECT * FROM KhachThue trả về List<KhachThue>
            List<KhachThue> listKhach = khachThueDAO.getAll(); 

            if (listKhach != null && !listKhach.isEmpty()) {
                // Biến nguyên cái List thành JSON mảng [...]
                out.print(gson.toJson(listKhach)); 
            } else {
                // Trả về mảng rỗng nếu không có ai
                out.print("[]");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
        out.flush();
    }
}