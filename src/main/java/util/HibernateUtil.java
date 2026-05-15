package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import entity.TaiKhoan;
import entity.Phong;
import entity.HoaDon;
import entity.ChiTietHoaDon;

public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            // Tạo SessionFactory từ hibernate.cfg.xml
            return new Configuration().configure("hibernate.cfg.xml")
                    .addAnnotatedClass(TaiKhoan.class)
                    .addAnnotatedClass(Phong.class)
                    .addAnnotatedClass(HoaDon.class)
                    .addAnnotatedClass(ChiTietHoaDon.class)
                    .buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Lỗi khởi tạo SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        // Đóng các kết nối khi không dùng nữa
        getSessionFactory().close();
    }
}