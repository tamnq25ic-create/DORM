package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import dao.PhongDAO;
import entity.Phong;

// 1. Đặt cái tên đường dẫn để App gọi tới
@WebServlet("/api/danh-sach-phong")
public class PhongAPIController extends HttpServlet {
    private PhongDAO phongDAO = new PhongDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        // Gọi hàm lấy danh sách phòng từ DAO của ông
        List<Phong> ds = phongDAO.layDanhSachPhong();
        
        // Dùng GSON để biến danh sách thành chuỗi JSON
        Gson gson = new Gson();
        String json = gson.toJson(ds);
        
        PrintWriter out = response.getWriter();
        out.print(json);
        out.flush();
    }
}