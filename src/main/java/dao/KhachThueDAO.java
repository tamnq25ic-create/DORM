package dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import entity.KhachThue;
import entity.Phong;
import util.HibernateUtil;

public class KhachThueDAO {
    
    // Hàm cũ: Lấy 1 người theo ID
    public KhachThue getByMaTK(int maTK) {
        KhachThue khach = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            khach = session.get(KhachThue.class, maTK); 
        } catch (Exception e) {
            e.printStackTrace();
        }
        return khach;
    }

    // ==========================================
    // ĐÃ SỬA HÀM NÀY: FIX LỖI KHÔNG HIỆN PHÒNG BÊN ANDROID
    // ==========================================
    public List<KhachThue> getAll() {
        List<KhachThue> listKhach = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Ép Hibernate phải kéo luôn thông tin Phòng của khách lên
            String hql = "SELECT k FROM KhachThue k LEFT JOIN FETCH k.phong";
            listKhach = session.createQuery(hql, KhachThue.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listKhach;
    }

    // ==========================================
    // HÀM MỚI TẠO: THÊM KHÁCH THUÊ VÀO DATABASE
    // ==========================================
    public boolean addKhachThue(KhachThue khach) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // 1. FIX LỖI TRANSIENT PHÒNG & LỖI 500 (KHÓA NGOẠI)
            if (khach.getPhong() != null) {
                if (khach.getPhong().getMaPhong() > 0) {
                    // Nếu mã phòng > 0 (Khách đã xếp phòng): Lấy phòng từ DB lên để nối vào
                    entity.Phong realPhong = session.get(entity.Phong.class, khach.getPhong().getMaPhong());
                    khach.setPhong(realPhong);
                } else {
                    // Nếu mã phòng = 0 (Khách chưa xếp phòng): Ép thẳng về NULL 
                    // Để Hibernate truyền chữ NULL xuống SQL Server thay vì số 0
                    khach.setPhong(null);
                }
            }

            // 2. LƯU KHÁCH THUÊ VÀO DATABASE
            session.save(khach); 

            // 3. TỰ ĐỘNG TẠO TÀI KHOẢN CHO KHÁCH
            entity.TaiKhoan tk = new entity.TaiKhoan();
            tk.setHoTen(khach.getTenKhach());
            tk.setSdt(khach.getSdt());         // Lấy SĐT làm Username
            tk.setMatKhau("123");              // Mật khẩu mặc định là 123
            tk.setVaiTro("User");              // Vai trò là người dùng (khách thuê)
            
            // Lưu tài khoản mới
            session.save(tk);

            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteKhachThue(int maKhach) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            
            // 1. Lấy thông tin khách ra trước khi xóa
            KhachThue khach = session.get(KhachThue.class, maKhach);
            
            if (khach != null) {
                String sdtCuaKhach = khach.getSdt(); // Giữ lại SDT để tí nữa tìm tài khoản

                // 2. XÓA KHÁCH THUÊ TRƯỚC
                // (Lưu ý: Nếu có Hợp đồng/Hóa đơn liên quan, sếp phải xóa tụi nó trước nữa nhé)
                session.delete(khach);

                // 3. XÓA TÀI KHOẢN SAU (Khớp theo SDT)
                if (sdtCuaKhach != null && !sdtCuaKhach.isEmpty()) {
                    String hqlDeleteTK = "DELETE FROM TaiKhoan tk WHERE tk.sdt = :sdt";
                    session.createQuery(hqlDeleteTK)
                           .setParameter("sdt", sdtCuaKhach)
                           .executeUpdate();
                }
                
                transaction.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            // Log lỗi để sếp biết tại sao không xóa được (thường là do dính Hợp đồng)
            System.out.println("LỖI XÓA: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }
}