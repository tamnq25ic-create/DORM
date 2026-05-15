package Servlet;

import com.google.gson.Gson;
import entity.ThongKe;
import org.hibernate.Session;
import util.HibernateUtil; 

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/api/admin/thong-ke")
public class ThongKeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Access-Control-Allow-Origin", "*");

        double tongDoanhThu = 0;
        int phongTrong = 0;
        int khachThue = 0;
        int hoaDonNo = 0;
        int suCo = 0;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            // 1. Tổng doanh thu (Đã thanh toán)
            String hqlDoanhThu = "SELECT SUM(h.tongTien) FROM HoaDon h WHERE h.trangThai LIKE '%Da_Thanh_Toan%' OR h.trangThai LIKE '%Đã thanh toán%'";
            Object resDoanhThu = session.createQuery(hqlDoanhThu).uniqueResult();
            tongDoanhThu = (resDoanhThu != null) ? ((Number) resDoanhThu).doubleValue() : 0.0;

            // 2. Số phòng trống (Dùng quét Java cho chắc)
            List<entity.Phong> tatCaPhong = session.createQuery("from Phong", entity.Phong.class).getResultList();
            for (entity.Phong p : tatCaPhong) {
                String tt = p.getTrangThai();
                if (tt != null) {
                    String cleanTT = tt.toLowerCase();
                    if (cleanTT.contains("trống") || cleanTT.contains("trong")) {
                        phongTrong++;
                    }
                }
            }

            // 3. Số khách thuê
            String hqlKhach = "SELECT COUNT(k) FROM KhachThue k";
            Object resKhach = session.createQuery(hqlKhach).uniqueResult();
            khachThue = (resKhach != null) ? ((Number) resKhach).intValue() : 0;

            // 4. Số hóa đơn nợ (Chưa thanh toán)
            List<entity.HoaDon> tatCaHoaDon = session.createQuery("from HoaDon", entity.HoaDon.class).getResultList();
            for (entity.HoaDon h : tatCaHoaDon) {
                String tt = h.getTrangThai();
                if (tt != null) {
                    String cleanTT = tt.toLowerCase();
                    if (cleanTT.contains("chua") || cleanTT.contains("chưa") || cleanTT.contains("nợ")) {
                        hoaDonNo++;
                    }
                }
            }

            // 5. Số sự cố ĐANG CHỜ XỬ LÝ (SỬA LẠI CHỖ NÀY ĐỂ NHẢY SỐ)
            List<entity.SuaChua> tatCaSuCo = session.createQuery("from SuaChua", entity.SuaChua.class).getResultList();
            suCo = 0;
            for (entity.SuaChua s : tatCaSuCo) {
                String tt = s.getTrangThai();
                if (tt != null) {
                    String cleanTT = tt.toLowerCase().trim();
                    // Chấp nhận cả 'cho xu ly', 'cho_xu_ly', 'chờ xử lý'
                    if (cleanTT.contains("cho") || cleanTT.contains("chờ") || cleanTT.contains("đang chờ")) {
                        suCo++;
                    }
                }
            }
            System.out.println("DEBUG DASHBOARD: Tim thay " + suCo + " su co dang cho xu ly");

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(500);
            response.getWriter().write("{\"status\":\"error\", \"message\": \"" + e.getMessage() + "\"}");
            return;
        }

        // Trả kết quả về cho App Android
        ThongKe thongKeData = new ThongKe(tongDoanhThu, phongTrong, khachThue, hoaDonNo, suCo);
        PrintWriter out = response.getWriter();
        out.print(new Gson().toJson(thongKeData));
        out.flush();
    }
}