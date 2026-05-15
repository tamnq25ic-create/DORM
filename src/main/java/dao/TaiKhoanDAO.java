package dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import entity.TaiKhoan;
import entity.KhachThue; 
import util.HibernateUtil;

public class TaiKhoanDAO {

    public TaiKhoanDAO() {
    }

    public TaiKhoan kiemTraDangNhap(String sdt, String mk) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            
            // 1. Kiểm tra tài khoản trước
            String hql = "FROM TaiKhoan WHERE sdt = :sdt AND matKhau = :mk";
            Query<TaiKhoan> query = session.createQuery(hql, TaiKhoan.class);
            query.setParameter("sdt", sdt);
            query.setParameter("mk", mk);
            
            TaiKhoan user = query.uniqueResult(); 
            
            // 2. Nếu đăng nhập đúng và là USER (khách thuê)
            if (user != null && !"ADMIN".equalsIgnoreCase(user.getVaiTro())) {
                // FIX 1: HQL phải dùng tên biến 'sdt' trong class KhachThue.java
                String hqlKhach = "FROM KhachThue WHERE sdt = :sdt"; 
                Query<KhachThue> queryKhach = session.createQuery(hqlKhach, KhachThue.class);
                queryKhach.setParameter("sdt", sdt);
                
                KhachThue khach = queryKhach.uniqueResult();
                
                // 3. Lấy được Khách thì nhét Data vào object user (nhờ có @Transient)
                if (khach != null) {
                    // FIX 2: Check null Phong rồi mới lấy getMaPhong()
                    if (khach.getPhong() != null) {
                        user.setMaPhong(khach.getPhong().getMaPhong());
                    }
                    user.setHoTen(khach.getTenKhach());
                }
            }
            
            return user; 
            
        } catch (Exception e) {
            System.err.println("Lỗi trong quá trình đăng nhập: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    // ========================================================
    // THÊM 2 HÀM XỬ LÝ QUÊN MẬT KHẨU (CHUẨN HIBERNATE)
    // ========================================================

    // 1. Kiểm tra xem số điện thoại có tồn tại trong DB không
    public boolean kiemTraTonTaiSdt(String sdt) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Dùng COUNT để đếm số lượng tài khoản có SĐT này
            String hql = "SELECT COUNT(t) FROM TaiKhoan t WHERE t.sdt = :sdt";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("sdt", sdt);
            
            Long count = query.uniqueResult();
            return count != null && count > 0;
        } catch (Exception e) {
            System.err.println("Lỗi kiểm tra SĐT: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // 2. Cập nhật mật khẩu mới vào DB
    public boolean capNhatMatKhauMoi(String sdt, String matKhauMoi) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Mở Transaction vì đây là thao tác Update thay đổi dữ liệu
            transaction = session.beginTransaction();
            
            String hql = "UPDATE TaiKhoan SET matKhau = :mk WHERE sdt = :sdt";
            Query<?> query = session.createQuery(hql);
            query.setParameter("mk", matKhauMoi);
            query.setParameter("sdt", sdt);
            
            int result = query.executeUpdate();
            
            // Commit để lưu thay đổi xuống Database
            transaction.commit();
            return result > 0;
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback(); // Nếu lỗi thì Rollback lại tránh hỏng data
            }
            System.err.println("Lỗi cập nhật mật khẩu: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // ========================================================
    // THÊM HÀM XỬ LÝ ĐỔI MẬT KHẨU ADMIN (TRONG DASHBOARD)
    // ========================================================
    public boolean doiMatKhauAdmin(String sdt, String matKhauCu, String matKhauMoi) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            // Dùng UPDATE thẳng luôn cho lẹ, điều kiện là phải khớp cả SĐT lẫn Mật khẩu cũ
            String hql = "UPDATE TaiKhoan SET matKhau = :mkMoi WHERE sdt = :sdt AND matKhau = :mkCu";
            Query<?> query = session.createQuery(hql);
            query.setParameter("mkMoi", matKhauMoi);
            query.setParameter("sdt", sdt);
            query.setParameter("mkCu", matKhauCu);
            
            int result = query.executeUpdate(); // Nếu đúng sdt + pass cũ thì nó update và trả về số > 0
            
            transaction.commit();
            return result > 0; // Trả về true nếu update thành công
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback(); 
            }
            System.err.println("Lỗi đổi mật khẩu Admin: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}