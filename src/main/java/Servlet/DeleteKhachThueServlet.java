package Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil; 
import entity.KhachThue;   

@WebServlet("/api/khachthue/delete") 
public class DeleteKhachThueServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String maKhachStr = request.getParameter("maKhach");
            
            if (maKhachStr != null && !maKhachStr.isEmpty()) {
                int maKhach = Integer.parseInt(maKhachStr);
                boolean isDeleted = false;
                Transaction tx = null;
                
                try (Session session = HibernateUtil.getSessionFactory().openSession()) {
                    tx = session.beginTransaction();

                    // 1. Dọn Chi Tiết Hóa Đơn (Dùng SubQuery lồng nhau để tránh lỗi JOIN của SQL Server)
                    String hqlCTHD = "DELETE FROM ChiTietHoaDon WHERE hoaDon.maHD IN " +
                                     "(SELECT maHD FROM HoaDon WHERE hopDong.maHopDong IN " +
                                     "(SELECT maHopDong FROM HopDong WHERE khachThue.maKhach = :id))";
                    session.createQuery(hqlCTHD).setParameter("id", maKhach).executeUpdate();

                    // 2. Dọn Hóa Đơn (Dùng SubQuery lấy mã hợp đồng của khách)
                    String hqlHD = "DELETE FROM HoaDon WHERE hopDong.maHopDong IN " +
                                   "(SELECT maHopDong FROM HopDong WHERE khachThue.maKhach = :id)";
                    session.createQuery(hqlHD).setParameter("id", maKhach).executeUpdate();

                    // 3. Dọn Hợp Đồng (Bảng này nối trực tiếp Khách Thuê nên không bị lỗi JOIN)
                    String hqlHopDong = "DELETE FROM HopDong WHERE khachThue.maKhach = :id";
                    session.createQuery(hqlHopDong).setParameter("id", maKhach).executeUpdate();

                    // 4. Bứng gốc Khách Thuê
                    KhachThue khach = session.get(KhachThue.class, maKhach);
                    if (khach != null) {
                        session.delete(khach);
                    }

                    tx.commit();
                    isDeleted = true;
                } catch (Exception e) {
                    if (tx != null) tx.rollback();
                    System.out.println("LỖI XÓA KHÁCH THUÊ: " + e.getMessage());
                    e.printStackTrace();
                }
                
                if (isDeleted) {
                    response.setStatus(HttpServletResponse.SC_OK);
                    out.print("thanh cong");
                } else {
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    out.print("that bai");
                }
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("thieu du lieu");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("loi server");
        } finally {
            out.close();
        }
    }
}