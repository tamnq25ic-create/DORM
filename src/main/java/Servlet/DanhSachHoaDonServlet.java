package Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import java.util.List;
import dao.HoaDonDAO;
import entity.HoaDon;

@WebServlet("/api/hoadon/all")
public class DanhSachHoaDonServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        HoaDonDAO dao = new HoaDonDAO();
        List<HoaDon> list = dao.getAllHoaDon();

        // Dùng thư viện Gson để biến List thành JSON
        String json = new Gson().toJson(list);
        response.getWriter().write(json);
    }
}
