package dao;

import entity.HoaDon;
import entity.ChiTietHoaDon;
import entity.Phong;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query; // Import thêm cái này để dùng Query
import util.HibernateUtil;
import java.util.ArrayList;
import java.util.List;

public class HoaDonDAO {

    // 1. Tạo hóa đơn 
    public void createFullHoaDon(int maPhong, String ky, List<ChiTietHoaDon> items) {
        Transaction trans = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            trans = session.beginTransaction();
            HoaDon hd = new HoaDon();
            Phong phong = session.get(Phong.class, maPhong);
            hd.setPhong(phong);
            hd.setKyThanhToan(ky);
            hd.setTrangThai("Chưa thanh toán");

            double finalTongTien = 0;
            for (ChiTietHoaDon item : items) {
                double tt = item.getSoLuong() * item.getDonGia();
                item.setThanhTien(tt);
                finalTongTien += tt;
                hd.addChiTiet(item);
            }
            // 💡 Lưu ý: Nếu ở bước tạo hóa đơn mà sếp chưa cộng tiền phòng vào items, 
            // thì sếp có thể gọi hàm số 6 ở dưới cùng để nó tự động cộng chuẩn luôn nhé!
            hd.setTongTien(finalTongTien);
            session.save(hd);
            trans.commit();
        } catch (Exception e) {
            if (trans != null) trans.rollback();
            e.printStackTrace();
        }
    }

    // 2. Lấy hóa đơn theo phòng (Đã fix: Thêm JOIN FETCH hd.phong)
    public List<HoaDon> getHoaDonByMaPhong(int maPhong) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Phải có JOIN FETCH thì Android mới nhận được data của Phòng
            String hql = "SELECT hd FROM HoaDon hd JOIN FETCH hd.phong WHERE hd.phong.maPhong = :maPhong ORDER BY hd.maHD DESC";
            List<HoaDon> list = session.createQuery(hql, HoaDon.class)
                                       .setParameter("maPhong", maPhong)
                                       .list();
            for (HoaDon hd : list) {
                hd.getDanhSachChiTiet().size(); 
                for (ChiTietHoaDon ct : hd.getDanhSachChiTiet()) {
                    ct.setHoaDon(null); 
                }
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // 3. Thanh toán (Bên User: Update trạng thái chờ duyệt)
    public boolean thanhToanTatCaHoaDonPhong(int maPhong) {
        Transaction trans = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            trans = session.beginTransaction();
            String hql = "UPDATE HoaDon hd SET hd.trangThai = 'Chờ xác nhận' WHERE hd.phong.maPhong = :maPhong AND hd.trangThai = 'Chưa thanh toán'";
            session.createQuery(hql).setParameter("maPhong", maPhong).executeUpdate();
            trans.commit();
            return true;
        } catch (Exception e) {
            if (trans != null) trans.rollback();
            e.printStackTrace();
            return false;
        }
    }

    // 4. Lấy TẤT CẢ hóa đơn cho Admin (Đã fix: Thêm JOIN FETCH hd.phong)
    public List<HoaDon> getAllHoaDon() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Ưu tiên "Chờ xác nhận" lên đầu, và PHẢI JOIN FETCH Phong
            String hql = "SELECT hd FROM HoaDon hd JOIN FETCH hd.phong ORDER BY CASE WHEN hd.trangThai = 'Chờ xác nhận' THEN 1 ELSE 2 END, hd.maHD DESC";
            List<HoaDon> list = session.createQuery(hql, HoaDon.class).list();
            
            for (HoaDon hd : list) {
                if (hd.getDanhSachChiTiet() != null) {
                    hd.getDanhSachChiTiet().size();
                    for (ChiTietHoaDon ct : hd.getDanhSachChiTiet()) {
                        ct.setHoaDon(null);
                    }
                }
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // 5. HÀM MỚI (CHỐT HẠ): Admin xác nhận thu tiền, cập nhật Database
    public boolean xacNhanThanhToan(int maHD) {
        Transaction trans = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            trans = session.beginTransaction();
            
            // Tìm hóa đơn
            HoaDon hd = session.get(HoaDon.class, maHD);
            if (hd != null) {
                // Đổi thành Đã thanh toán
                hd.setTrangThai("Đã thanh toán"); 
                
                session.update(hd);
                trans.commit(); // Lưu vào SQL
                return true;
            }
            return false;
        } catch (Exception e) {
            if (trans != null) trans.rollback();
            e.printStackTrace();
            return false;
        }
    }

    // =================================================================================
    // 6. 🌟 HÀM RESET VÀ TÍNH LẠI TỔNG TIỀN CHUẨN (GIÁ PHÒNG + TỔNG CHI PHÍ KHÁC)
    // =================================================================================
    public boolean capNhatTongTienChuan(int maHD) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // 1. Tìm Hóa Đơn đang cần tính tiền
            HoaDon hoaDon = session.get(HoaDon.class, maHD);
            if (hoaDon == null) return false;

            // 2. LẤY GIÁ PHÒNG (Giả sử Entity Phong của sếp có hàm getGiaPhong trả về double)
            double tienPhong = 0;
            if (hoaDon.getPhong() != null) {
                tienPhong = hoaDon.getPhong().getGiaThue(); 
            }

            // 3. TÍNH TỔNG CHI TIẾT (Điện, Nước, Rác, Phụ phí...)
            // Dùng Double.class để khớp với kiểu dữ liệu của sếp
            String hqlSum = "SELECT SUM(c.thanhTien) FROM ChiTietHoaDon c WHERE c.hoaDon.maHD = :maHD";
            Query<Double> querySum = session.createQuery(hqlSum, Double.class);
            querySum.setParameter("maHD", maHD);
            
            Double tongChiPhiKhac = querySum.uniqueResult();
            if (tongChiPhiKhac == null) {
                tongChiPhiKhac = 0.0;
            }

            // 4. CHỐT CÔNG THỨC: TỔNG TIỀN = GIÁ PHÒNG + CHI PHÍ KHÁC
            double tongTienChuan = tienPhong + tongChiPhiKhac;
            
            // Cập nhật lại vào đối tượng Hóa Đơn
            hoaDon.setTongTien(tongTienChuan);

            // 5. Lưu xuống Database
            session.update(hoaDon);
            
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