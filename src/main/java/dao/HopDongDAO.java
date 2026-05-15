package dao; 

import entity.HopDong;
import entity.KhachThue;
import entity.Phong; 
import entity.HoaDon; 
import util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class HopDongDAO {

    // 1. Lấy toàn bộ danh sách Hợp Đồng
    public List<HopDong> getAllHopDong() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<HopDong> list = null;
        try {
            // 💡 HQL tự động lấy luôn cột NgayVaoO vì nó đã được định nghĩa trong Entity
            String hql = "SELECT hd FROM HopDong hd JOIN FETCH hd.khachThue JOIN FETCH hd.phong";
            Query<HopDong> query = session.createQuery(hql, HopDong.class);
            list = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return list;
    }

    // 2. Lấy 1 Hợp Đồng theo Mã
    public HopDong getHopDongById(int maHopDong) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        HopDong hd = null;
        try {
            hd = session.get(HopDong.class, maHopDong);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return hd;
    }

    // 3. Thêm Hợp Đồng mới + ĐỔI TRẠNG THÁI PHÒNG + GÁN PHÒNG CHO KHÁCH + TẠO HÓA ĐƠN CỌC
    public boolean insertHopDong(HopDong hd) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            
            KhachThue realKhach = null;
            if (hd.getKhachThue() != null) {
                realKhach = session.get(KhachThue.class, hd.getKhachThue().getMaKhach());
                hd.setKhachThue(realKhach);
            }
            
            Phong realPhong = null;
            if (hd.getPhong() != null) {
                realPhong = session.get(Phong.class, hd.getPhong().getMaPhong());
                hd.setPhong(realPhong);
                
                if (realPhong != null) {
                    realPhong.setTrangThai("Đã Thuê");
                    session.update(realPhong);
                }
            }

            // 🚨 ĐÂY NÈ SẾP: Gán phòng cho khách thuê và lưu lại 🚨
            if (realKhach != null && realPhong != null) {
                realKhach.setPhong(realPhong);
                session.update(realKhach);
            }

            // 💡 Hibernate tự động lưu thêm cột NgayVaoO từ object hd
            session.save(hd);

            // TỰ ĐỘNG TẠO HÓA ĐƠN TIỀN CỌC
            if (hd.getTienCoc() > 0) {
                HoaDon hoaDonCoc = new HoaDon(); 
                hoaDonCoc.setPhong(hd.getPhong());
                hoaDonCoc.setHopDong(hd); 
                hoaDonCoc.setKyThanhToan("Tiền cọc - HĐ " + hd.getMaHopDong()); 
                hoaDonCoc.setTongTien(hd.getTienCoc()); 
                hoaDonCoc.setTrangThai("Chưa thanh toán"); 

                session.save(hoaDonCoc);
            }

            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("LỖI LƯU HỢP ĐỒNG: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    // 4. Cập nhật Hợp Đồng
    public boolean updateHopDong(HopDong hd) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            // 💡 Cập nhật tự động lấy luôn dữ liệu NgayVaoO nếu có chỉnh sửa
            session.update(hd);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    // 5. Xóa Hợp Đồng (XÓA KÈM HÓA ĐƠN + NHẢ PHÒNG TRỐNG + GỠ PHÒNG KHỎI KHÁCH)
    public boolean deleteHopDong(int maHopDong) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();

            HopDong hd = session.get(HopDong.class, maHopDong);
            
            if (hd != null) {
                // Bước 1: Xóa tất cả Hóa Đơn (và Chi Tiết Hóa Đơn) của Hợp Đồng này
                String hqlDeleteHoaDon = "DELETE FROM HoaDon h WHERE h.hopDong.maHopDong = :id";
                session.createQuery(hqlDeleteHoaDon)
                       .setParameter("id", maHopDong)
                       .executeUpdate();

                // Bước 2: Trả lại trạng thái phòng thành "Trống"
                Phong phong = hd.getPhong();
                if (phong != null) {
                    phong.setTrangThai("Trống");
                    session.update(phong);
                }

                // 🚨 BƯỚC 2.5 NÈ SẾP: Gỡ phòng khỏi khách thuê (set về null) 🚨
                KhachThue khach = hd.getKhachThue();
                if (khach != null) {
                    khach.setPhong(null);
                    session.update(khach);
                }

                // Bước 3: Cuối cùng mới xóa Hợp Đồng
                session.delete(hd);
                
                transaction.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Lỗi khi xóa hợp đồng: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    // 6. Lấy Hợp Đồng theo Mã Khách
    public List<HopDong> getHopDongByMaKhach(int maKhach) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<HopDong> list = null;
        try {
            String hql = "SELECT hd FROM HopDong hd JOIN FETCH hd.khachThue JOIN FETCH hd.phong WHERE hd.khachThue.maKhach = :maKhach";
            Query<HopDong> query = session.createQuery(hql, HopDong.class);
            query.setParameter("maKhach", maKhach);
            list = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return list;
    }
}