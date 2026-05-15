package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class DangKyController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Cấu hình SQL Server
    private final String JDBC_URL = "jdbc:sqlserver://localhost:1433;databaseName=QLTRO;encrypt=true;trustServerCertificate=true;";
    private final String JDBC_USER = "sa";
    private final String JDBC_PASS = "123456789"; 

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        request.getRequestDispatcher("/dangky.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        // Lấy dữ liệu form
        String hoTen = request.getParameter("hoTen");
        String sdt = request.getParameter("soDienThoai");
        String mk = request.getParameter("matKhau");
        String xn_mk = request.getParameter("xacNhanMatKhau");
        String vaiTro = "User"; // Mặc định User

        // 1. Kiểm tra xác nhận mật khẩu
        if (mk == null || !mk.equals(xn_mk)) {
            request.setAttribute("message", "Mật khẩu xác nhận không khớp!");
            request.getRequestDispatcher("/dangky.jsp").forward(request, response);
            return;
        }

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS)) {

                // 2. KIỂM TRA TRÙNG TÊN HOẶC SỐ ĐIỆN THOẠI BÊN BẢNG TÀI KHOẢN
                String checkSql = "SELECT COUNT(*) FROM TaiKhoan WHERE HoTen = ? OR SoDienThoai = ?";
                PreparedStatement checkPs = conn.prepareStatement(checkSql);
                checkPs.setNString(1, hoTen); // Ép kiểu NVARCHAR
                checkPs.setString(2, sdt);
                ResultSet rs = checkPs.executeQuery();

                if (rs.next() && rs.getInt(1) > 0) {
                    request.setAttribute("message", "Họ tên hoặc Số điện thoại này đã được đăng ký!");
                    request.getRequestDispatcher("/dangky.jsp").forward(request, response);
                    return;
                }

                // 3. THỰC HIỆN TẠO TÀI KHOẢN
                String sqlTK = "INSERT INTO TaiKhoan (HoTen, MatKhau, SoDienThoai, VaiTro) VALUES (?, ?, ?, ?)";
                PreparedStatement psTK = conn.prepareStatement(sqlTK);
                psTK.setNString(1, hoTen); 
                psTK.setString(2, mk);
                psTK.setString(3, sdt);
                psTK.setNString(4, vaiTro);

                int result = psTK.executeUpdate();
                
                if (result > 0) {
                    // 4. TẠO LUÔN HỒ SƠ KHÁCH THUÊ
                    // Khớp chính xác với cột TenKhach và SoDienThoai trong ảnh của bạn
                    // Các cột CCCD, NgayChuyenVao, MaPhong sẽ tự động nhận giá trị NULL
                    String sqlKT = "INSERT INTO KhachThue (TenKhach, SoDienThoai) VALUES (?, ?)";
                    PreparedStatement psKT = conn.prepareStatement(sqlKT);
                    psKT.setNString(1, hoTen);   // Ghi Họ Tên vào cột TenKhach (hỗ trợ Tiếng Việt)
                    psKT.setString(2, sdt);      // Ghi Số Điện Thoại
                    
                    psKT.executeUpdate(); // Chạy lệnh tạo khách thuê

                    // 5. CHUYỂN HƯỚNG SANG TRANG ĐĂNG NHẬP
                    response.sendRedirect("login");
                } else {
                    request.setAttribute("message", "Đăng ký thất bại, vui lòng thử lại!");
                    request.getRequestDispatcher("/dangky.jsp").forward(request, response);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi hệ thống: " + e.getMessage());
        }
    }
}