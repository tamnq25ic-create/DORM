package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.PhongDAO;
import entity.LichHen;

@WebServlet("/tongquan")
public class TongQuanController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    // Khởi tạo DAO (chứa các câu lệnh Hibernate HQL đã viết sẵn)
    private PhongDAO phongDAO = new PhongDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Fix lỗi font tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        try {
            // Gọi các hàm Hibernate từ PhongDAO
            long tongPhong = phongDAO.getSoPhongTong();
            long phongTrong = phongDAO.getSoPhongTrong();
            double doanhThu = phongDAO.getTongDoanhThu();
            long lichHenMoi = phongDAO.getSoLichHenMoi();
            
            // Lấy danh sách lịch hẹn (Đã có sẵn JOIN lấy tên phòng trong Hibernate DAO)
            List<LichHen> dsLichHen = phongDAO.layTatCaLichHen();

            // Đóng gói dữ liệu để gửi sang giao diện (JSP)
            // Lưu ý: Đặt tên attribute chuẩn khớp với ${...} trong file dashboard.jsp
            request.setAttribute("tongPhong", tongPhong);
            request.setAttribute("phongTrong", phongTrong);
            request.setAttribute("doanhThu", doanhThu);
            request.setAttribute("lichHenMoi", lichHenMoi);
            request.setAttribute("dsLichHen", dsLichHen);

            // Chuyển hướng sang trang giao diện
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            // Nếu lỗi thì văng dòng chữ báo lỗi nhẹ ra console
            System.out.println("Lỗi load Tổng Quan Hibernate: " + e.getMessage());
        }
    }
}