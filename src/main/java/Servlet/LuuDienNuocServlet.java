package Servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.google.gson.Gson;

import entity.HoaDon;
import entity.Phong;
import entity.ChiTietHoaDon;
import entity.DienNuocRequest;
import util.HibernateUtil;

@WebServlet("/api/dien-nuoc/luu")
public class LuuDienNuocServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json; charset=UTF-8");
        request.setCharacterEncoding("UTF-8");
        
        // Đọc dữ liệu từ Android gửi lên
        DienNuocRequest data = new Gson().fromJson(request.getReader(), DienNuocRequest.class);
        if (data == null) {
            response.setStatus(400);
            response.getWriter().print("{\"status\":\"error\", \"message\":\"Dữ liệu gửi lên trống!\"}");
            return;
        }

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        
        try {
            // 1. Chuẩn hóa Kỳ thanh toán (Rất quan trọng để check trùng)
            // Ví dụ: Android gửi tháng 5, năm 2026 -> "Tháng 05/2026"
            String kyTT = String.format("Tháng %02d/%d", data.getThang(), data.getNam());
            
            // 2. Tìm hóa đơn đã tồn tại
            HoaDon hd = (HoaDon) session.createQuery("FROM HoaDon WHERE phong.maPhong = :mP AND kyThanhToan = :ky")
                                        .setParameter("mP", data.getMaPhong())
                                        .setParameter("ky", kyTT)
                                        .uniqueResult();
            
            if (hd == null) {
                // --- TRƯỜNG HỢP CHƯA CÓ: TẠO MỚI ---
                System.out.println(">>> [NEW] Tạo hóa đơn mới cho Phòng " + data.getMaPhong() + " - " + kyTT);
                hd = new HoaDon();
                Phong p = session.get(Phong.class, data.getMaPhong());
                if (p == null) throw new Exception("Không tìm thấy phòng!");
                
                hd.setPhong(p);
                hd.setKyThanhToan(kyTT);
                hd.setNgayLap(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
                hd.setTrangThai("Chưa thanh toán");
                session.save(hd); 
            } else {
                // --- TRƯỜNG HỢP CÓ RỒI: CHỈ CẬP NHẬT ---
                System.out.println(">>> [UPDATE] Đã thấy hóa đơn cũ ID: " + hd.getMaHD() + ". Tiến hành ghi đè số liệu.");
                // Nếu khách đã thanh toán rồi thì không cho sửa nữa (Tùy sếp quyết định)
                if ("Đã thanh toán".equals(hd.getTrangThai())) {
                    throw new Exception("Hóa đơn kỳ này đã thanh toán, không thể chỉnh sửa!");
                }
            }

            // 3. Cập nhật Chi tiết (Dùng hàm saveOrUpdate bên dưới)
            saveOrUpdateChiTiet(session, hd, "Tiền Điện", data.getSoDienCu(), data.getSoDienMoi(), 3500.0);
            saveOrUpdateChiTiet(session, hd, "Tiền Nước", data.getSoNuocCu(), data.getSoNuocMoi(), 15000.0);

            // 4. Tính toán tổng tiền
            double tienDien = (data.getSoDienMoi() - data.getSoDienCu()) * 3500.0;
            double tienNuoc = (data.getSoNuocMoi() - data.getSoNuocCu()) * 15000.0;
            double giaPhong = (hd.getPhong() != null) ? hd.getPhong().getGiaThue() : 0;
            
            double tongCong = tienDien + tienNuoc + giaPhong;
            
            hd.setTongTien(tongCong);
            session.update(hd); 

            tx.commit();
            response.getWriter().print("{\"status\":\"success\", \"message\":\"" + (hd.getMaHD() > 0 ? "Cập nhật" : "Lưu") + " thành công\", \"tongTien\":" + tongCong + "}");
            
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            response.setStatus(500);
            response.getWriter().print("{\"status\":\"error\", \"message\":\"" + e.getMessage() + "\"}");
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    private void saveOrUpdateChiTiet(Session session, HoaDon hd, String loai, int cu, int moi, double gia) {
        // Tìm dòng chi tiết cũ để tránh đẻ thêm dòng mới trong cùng 1 hóa đơn
        ChiTietHoaDon ct = (ChiTietHoaDon) session.createQuery("FROM ChiTietHoaDon WHERE hoaDon.maHD = :mHD AND loaiKhoanThu = :l")
                                                  .setParameter("mHD", hd.getMaHD())
                                                  .setParameter("l", loai)
                                                  .uniqueResult();
        if (ct == null) {
            ct = new ChiTietHoaDon();
            ct.setHoaDon(hd);
            ct.setLoaiKhoanThu(loai);
        }
        
        ct.setChiSoCu(cu);
        ct.setChiSoMoi(moi);
        ct.setSoLuong((double)moi - cu);
        ct.setDonGia(gia);
        ct.setThanhTien(((double)moi - cu) * gia);
        
        session.saveOrUpdate(ct);
    }
}