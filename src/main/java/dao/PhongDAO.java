package dao;

import java.util.List;    
import org.hibernate.Session;
import org.hibernate.query.Query;

import entity.Phong;
import entity.KhachThue;    
import entity.HoaDon;
import entity.HopDong;
import entity.LichHen;
import util.HibernateUtil; 

public class PhongDAO {
    
    public PhongDAO() {
    }

    // --- 1. NHÓM HÀM LẤY DANH SÁCH ---

    public List<Phong> layDanhSachPhong() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Phong", Phong.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ĐÃ SỬA: Dùng LEFT JOIN FETCH để chống N+1 Query, giúp trang Load mượt không bị treo
    public List<KhachThue> layTatCaKhachThue() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT DISTINCT k FROM KhachThue k LEFT JOIN FETCH k.phong ORDER BY k.maKhach DESC";
            return session.createQuery(hql, KhachThue.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<LichHen> layTatCaLichHen() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from LichHen", LichHen.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<HoaDon> layTatCaHoaDon() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from HoaDon", HoaDon.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // --- 2. NHÓM HÀM TÌM KIẾM ---

    public Phong getPhongById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Phong.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Phong> locDanhSachPhong(String khoangGia, String txtSearch) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Phong WHERE 1=1 ";
            if (txtSearch != null && !txtSearch.trim().isEmpty()) {
                hql += " AND tenPhong LIKE :search ";
            }
            if (khoangGia != null && !khoangGia.trim().isEmpty()) {
                if (khoangGia.equals("1")) hql += " AND giaThue < 3000000 ";
                else if (khoangGia.equals("2")) hql += " AND giaThue BETWEEN 3000000 AND 5000000 ";
                else if (khoangGia.equals("3")) hql += " AND giaThue > 5000000 ";
            }
            Query<Phong> query = session.createQuery(hql, Phong.class);
            if (txtSearch != null && !txtSearch.trim().isEmpty()) {
                query.setParameter("search", "%" + txtSearch.trim() + "%");
            }
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // --- 3. NHÓM HÀM THỐNG KÊ ---

    public long getSoPhongTong() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return (Long) session.createQuery("SELECT COUNT(p) FROM Phong p").uniqueResult();
        } catch (Exception e) {
            return 0;
        }
    }

    public long getSoPhongTrong() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Bao lô tất cả các trường hợp: "Đang Trống", "Trống", hoặc bị mất dấu thành "Trong"
            String hql = "SELECT COUNT(p) FROM Phong p WHERE p.trangThai LIKE :tt1 OR p.trangThai LIKE :tt2 OR p.trangThai = :tt3";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("tt1", "%Trống%");
            query.setParameter("tt2", "%Trong%"); 
            query.setParameter("tt3", "Đang Trống"); // Khớp 100% với hàm xoaHopDong sếp viết ở dưới
            
            Long result = query.uniqueResult();
            return result != null ? result : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public double getTongDoanhThu() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT SUM(h.tongTien) FROM HoaDon h WHERE h.trangThai LIKE :tt";
            Query<Double> query = session.createQuery(hql, Double.class);
            query.setParameter("tt", "%Thu%");
            Double total = query.uniqueResult();
            return total != null ? total : 0.0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0;
        }
    }

    public long getSoLichHenMoi() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT COUNT(l) FROM LichHen l WHERE l.trangThai LIKE :tt OR l.trangThai LIKE :tt2";
            Query<Long> query = session.createQuery(hql, Long.class);
            query.setParameter("tt", "%Chờ%");
            query.setParameter("tt2", "%Mới%");
            Long result = query.uniqueResult();
            return result != null ? result : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // --- 4. NHÓM HÀM THÊM, SỬA, XÓA, DUYỆT (Cần Transaction) ---

    public boolean xoaPhong(int maPhong) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            Phong p = session.get(Phong.class, maPhong);
            if (p != null) session.delete(p);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (session.getTransaction() != null) session.getTransaction().rollback();
            return false;
        } finally {
            session.close();
        }
    }

    public boolean duyetLichHen(int maHen) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            LichHen lh = session.get(LichHen.class, maHen);
            if (lh != null) {
                lh.setTrangThai("Đã Duyệt"); 
                session.update(lh);
            }
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (session.getTransaction() != null) session.getTransaction().rollback();
            return false;
        } finally {
            session.close();
        }
    }

    public boolean doiTrangThaiPhong(int maPhong) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            Phong p = session.get(Phong.class, maPhong);
            if (p != null) {
                String trangThai = p.getTrangThai();
                if (trangThai != null && (trangThai.contains("Trống") || trangThai.contains("Tr?ng"))) {
                    p.setTrangThai("Đã Thuê");
                } else {
                    p.setTrangThai("Đang Trống");
                }
                session.update(p);
            }
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (session.getTransaction() != null) session.getTransaction().rollback();
            return false;
        } finally {
            session.close();
        }
    }
    
    public boolean themPhong(Phong p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            session.save(p);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (session.getTransaction() != null) session.getTransaction().rollback();
            return false;
        } finally {
            session.close();
        }
    }
    
    public List<HopDong> layTatCaHopDong() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from HopDong", HopDong.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ĐÃ SỬA: Đổi từ HQL sang thao tác Object OOP để không bị lệch Cache
    public boolean themHopDong(HopDong hd, int maKhach, int maPhong) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            
            // 1. Lưu hợp đồng mới
            session.save(hd);

            // 2. Lấy đối tượng Phòng và Khách từ DB
            Phong p = session.get(Phong.class, maPhong);
            KhachThue k = session.get(KhachThue.class, maKhach);
            
            // 3. Cập nhật theo chuẩn OOP
            if (p != null && k != null) {
                k.setPhong(p);
                p.setTrangThai("Đã Thuê");
                
                session.update(k);
                session.update(p);
            }

            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            if (session.getTransaction() != null) {
                session.getTransaction().rollback();
            }
            return false;
        } finally {
            session.close();
        }
    }

    // =========================================================================
    // ĐÃ SỬA: Thay đổi y chang hàm thêm để lúc xóa không bị ngáo Cache
    // =========================================================================
    public boolean xoaHopDong(int maHD) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            
            HopDong hd = session.get(HopDong.class, maHD);
            
            if (hd != null) {
                // Lấy đối tượng phòng và khách trực tiếp từ hợp đồng
                Phong p = hd.getPhong();
                KhachThue k = hd.getKhachThue();

                // 1. Xóa hợp đồng
                session.delete(hd);

                // 2. Ép gỡ Phòng khỏi Khách Thuê và trả lại trạng thái (Chuẩn OOP)
                if (k != null) {
                    k.setPhong(null);
                    session.update(k);
                }

                if (p != null) {
                    p.setTrangThai("Đang Trống");
                    session.update(p);
                }
            }

            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace(); 
            if (session.getTransaction() != null) {
                session.getTransaction().rollback();
            }
            return false;
        } finally {
            session.close();
        }
    }

    public boolean themLichHen(LichHen lh, int maPhong) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            session.beginTransaction();
            // Lấy phòng từ database
            Phong phong = session.get(Phong.class, maPhong);

            if (phong != null) {
                // Mapping phòng vào lịch hẹn
                lh.setPhong(phong);

                // Nếu chưa có trạng thái thì set mặc định
                if (lh.getTrangThai() == null || lh.getTrangThai().trim().isEmpty()) {
                    lh.setTrangThai("Chờ Duyệt");
                }

                // Lưu lịch hẹn
                session.save(lh);
                session.getTransaction().commit();
                return true;
            }
            return false;

        } catch (Exception e) {
            e.printStackTrace();
            if (session.getTransaction() != null) {
                session.getTransaction().rollback();
            }
            return false;
        } finally {
            session.close();
        }
    }
    
    public List<LichHen> layLichHenTheoSDT(String sdt) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM LichHen l WHERE l.sdt = :sdt ORDER BY l.maHen DESC";
            Query<LichHen> query = session.createQuery(hql, LichHen.class);
            query.setParameter("sdt", sdt);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}