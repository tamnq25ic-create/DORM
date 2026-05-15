package dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import entity.ChiTietHoaDon;
import entity.HoaDon; 
import util.HibernateUtil;

public class ChiTietHoaDonDAO {

    // =======================================================
    // HÀM 1: Lấy danh sách chi tiết (Hàm cũ của sếp bị mất)
    // =======================================================
    public List<ChiTietHoaDon> getByMaHD(int maHD) {
        List<ChiTietHoaDon> list = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Dùng HQL (Hibernate Query Language) để lấy list
            String hql = "FROM ChiTietHoaDon WHERE maHD = :maHD";
            Query<ChiTietHoaDon> query = session.createQuery(hql, ChiTietHoaDon.class);
            query.setParameter("maHD", maHD);
            list = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // =======================================================
    // HÀM 2: Thêm phụ phí (Chuẩn Hibernate)
    // =======================================================
    public boolean themPhuPhi(int maHD, String loaiKhoanThu, double thanhTien) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // Lấy hóa đơn gốc lên để gắn vào chi tiết
            HoaDon hd = session.get(HoaDon.class, maHD);
            if (hd == null) return false;

            // Tạo chi tiết phụ phí mới
            ChiTietHoaDon phuPhi = new ChiTietHoaDon();
            phuPhi.setHoaDon(hd); // Gắn quan hệ với Hóa Đơn
            phuPhi.setLoaiKhoanThu(loaiKhoanThu);
            phuPhi.setThanhTien(thanhTien);

            // Lưu xuống Database
            session.save(phuPhi);
            
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
}