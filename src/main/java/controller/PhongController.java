package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.PhongDAO;
import dao.TaiKhoanDAO; // IMPORT THÊM DAO TÀI KHOẢN
import entity.Phong;
import entity.KhachThue;
import entity.LichHen;
import entity.HoaDon;
import entity.HopDong;
import entity.TaiKhoan; // IMPORT THÊM ENTITY TÀI KHOẢN

@WebServlet(urlPatterns = {
        "/trang-chu",
        "/danh-sach",
        "/admin",
        "/xoa-phong",
        "/duyet-hen",
        "/doi-trang-thai",
        "/them-phong",
        "/them-hop-dong",
        "/xoa-hop-dong",
        "/dat-lich-hen",
        "/lich-hen-cua-toi",
        "/doi-mat-khau" // THÊM URL PATTERN NÀY ĐỂ HỨNG FORM ĐỔI MẬT KHẨU
})
public class PhongController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private PhongDAO phongDAO = new PhongDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        String action = request.getServletPath();

        switch (action) {
            case "/trang-chu":
                List<Phong> listTrangChu = phongDAO.layDanhSachPhong();
                request.setAttribute("dsPhongTrangChu", listTrangChu);
                request.getRequestDispatcher("/trangchu.jsp").forward(request, response);
                break;

            case "/danh-sach":
                String khoangGia = request.getParameter("khoangGia");
                String txtSearch = request.getParameter("txtSearch");
                List<Phong> danhSach;
                if ((khoangGia != null && !khoangGia.isEmpty()) || (txtSearch != null && !txtSearch.isEmpty())) {
                    danhSach = phongDAO.locDanhSachPhong(khoangGia, txtSearch);
                } else {
                    danhSach = phongDAO.layDanhSachPhong();
                }
                request.setAttribute("dsPhong", danhSach);
                request.getRequestDispatcher("/danhsach.jsp").forward(request, response);
                break;

            case "/dat-lich-hen":
                String idPhong = request.getParameter("id");
                if (idPhong != null && !idPhong.trim().isEmpty()) {
                    Phong p = phongDAO.getPhongById(Integer.parseInt(idPhong));
                    request.setAttribute("phongHen", p);
                }
                request.getRequestDispatcher("/datlich.jsp").forward(request, response);
                break;

            case "/admin":
                request.setAttribute("tongPhong", phongDAO.getSoPhongTong());
                request.setAttribute("phongTrong", phongDAO.getSoPhongTrong());
                request.setAttribute("doanhThu", phongDAO.getTongDoanhThu());
                request.setAttribute("lichHenMoi", phongDAO.getSoLichHenMoi());
                request.setAttribute("dsPhong", phongDAO.layDanhSachPhong());
                request.setAttribute("dsKhach", phongDAO.layTatCaKhachThue());
                request.setAttribute("dsLichHen", phongDAO.layTatCaLichHen());
                request.setAttribute("dsHoaDon", phongDAO.layTatCaHoaDon());
                request.setAttribute("dsHopDong", phongDAO.layTatCaHopDong());
                request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
                break;

            case "/xoa-phong":
                String idXoaStr = request.getParameter("id");
                if (idXoaStr != null) phongDAO.xoaPhong(Integer.parseInt(idXoaStr));
                response.sendRedirect(request.getContextPath() + "/admin");
                break;

            case "/duyet-hen":
                String idHenStr = request.getParameter("id");
                if (idHenStr != null) phongDAO.duyetLichHen(Integer.parseInt(idHenStr));
                response.sendRedirect(request.getContextPath() + "/admin");
                break;

            case "/doi-trang-thai":
                String idDoiStr = request.getParameter("id");
                if (idDoiStr != null) phongDAO.doiTrangThaiPhong(Integer.parseInt(idDoiStr));
                response.sendRedirect(request.getContextPath() + "/admin");
                break;

            case "/xoa-hop-dong":
                String idHDStr = request.getParameter("id");
                if (idHDStr != null) phongDAO.xoaHopDong(Integer.parseInt(idHDStr));
                response.sendRedirect(request.getContextPath() + "/admin");
                break;

            case "/lich-hen-cua-toi":
                String sdtKhach = request.getParameter("sdt"); 
                if (sdtKhach != null && !sdtKhach.isEmpty()) {
                    List<LichHen> dsLichHen = phongDAO.layLichHenTheoSDT(sdtKhach);
                    request.setAttribute("dsLichHen", dsLichHen);
                }
                request.getRequestDispatcher("/my-appointments.jsp").forward(request, response);
                break;

            default:
                response.sendRedirect("trang-chu");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getServletPath();

        // --- 1. XỬ LÝ LƯU LỊCH HẸN (GIA CỐ LỖI NULL) ---
        if ("/dat-lich-hen".equals(action)) {
            try {
                String maPhongStr = request.getParameter("maPhong");
                // Đề phòng trường hợp JSP truyền tham số tên là 'id'
                if (maPhongStr == null || maPhongStr.trim().isEmpty()) {
                    maPhongStr = request.getParameter("id");
                }

                if (maPhongStr != null && !maPhongStr.trim().isEmpty()) {
                    int maPhong = Integer.parseInt(maPhongStr.trim());
                    String tenKhach = request.getParameter("tenKhach");
                    String sdt = request.getParameter("sdt");
                    String ngayHen = request.getParameter("ngayHen");

                    LichHen lh = new LichHen();
                    lh.setTenKhach(tenKhach);
                    lh.setSdt(sdt);
                    lh.setNgayHen(ngayHen);
                    lh.setTrangThai("Chờ Duyệt");

                    boolean kq = phongDAO.themLichHen(lh, maPhong);

                    if (kq) {
                        response.sendRedirect(request.getContextPath() + "/trang-chu?msg=success");
                    } else {
                        response.sendRedirect(request.getContextPath() + "/trang-chu?msg=fail");
                    }
                } else {
                    response.sendRedirect(request.getContextPath() + "/trang-chu?msg=error_no_id");
                }
            } catch (Exception e) {
                e.printStackTrace(); 
                response.sendRedirect(request.getContextPath() + "/trang-chu?msg=error");
            }
        }

        // --- 2. THÊM PHÒNG ---
        else if ("/them-phong".equals(action)) {
            try {
                String tenPhong = request.getParameter("tenPhong");
                String loaiPhong = request.getParameter("loaiPhong");
                double giaThue = Double.parseDouble(request.getParameter("giaThue"));
                String trangThai = request.getParameter("trangThai");

                Phong p = new Phong();
                p.setTenPhong(tenPhong);
                p.setLoaiPhong(loaiPhong);
                p.setGiaThue(giaThue);
                p.setTrangThai(trangThai);
                phongDAO.themPhong(p);
            } catch (Exception e) { e.printStackTrace(); }
            response.sendRedirect(request.getContextPath() + "/admin");
        }

        // --- 3. THÊM HỢP ĐỒNG ---
        else if ("/them-hop-dong".equals(action)) {
            try {
                int maKhach = Integer.parseInt(request.getParameter("maKhach"));
                int maPhong = Integer.parseInt(request.getParameter("maPhong"));
                String ngayBatDau = request.getParameter("ngayKy"); 
                String ngayVaoO = request.getParameter("ngayVaoO"); // 💡 THÊM LẤY DỮ LIỆU NGÀY VÀO Ở
                String ngayHetHan = request.getParameter("ngayHetHan"); 
                double tienCoc = Double.parseDouble(request.getParameter("tienCoc"));

                KhachThue khach = new KhachThue(); khach.setMaKhach(maKhach);
                Phong phong = new Phong(); phong.setMaPhong(maPhong);

                HopDong hd = new HopDong();
                hd.setKhachThue(khach);
                hd.setPhong(phong);
                hd.setNgayKy(java.sql.Date.valueOf(ngayBatDau));
                hd.setNgayVaoO(java.sql.Date.valueOf(ngayVaoO)); // 💡 SET VÀO ENTITY
                hd.setNgayHetHan(java.sql.Date.valueOf(ngayHetHan)); 
                hd.setTienCoc(tienCoc);
                hd.setTrangThai("Hiệu Lực"); 

                phongDAO.themHopDong(hd, maKhach, maPhong);
            } catch (Exception e) { e.printStackTrace(); }
            response.sendRedirect(request.getContextPath() + "/admin");
        }
        
        // --- 4. ĐỔI MẬT KHẨU ADMIN ---
        else if ("/doi-mat-khau".equals(action)) {
            try {
                String mkCu = request.getParameter("matKhauCu");
                String mkMoi = request.getParameter("matKhauMoi");
                String xacNhan = request.getParameter("xacNhanMatKhau");
                
                // Lấy đối tượng tài khoản đang đăng nhập từ Session
                TaiKhoan adminLogin = (TaiKhoan) request.getSession().getAttribute("userLogined");
                
                if (adminLogin == null) {
                    response.sendRedirect(request.getContextPath() + "/login.jsp?msg=chua_dang_nhap");
                    return;
                }
                
                String sdtAdmin = adminLogin.getSdt(); 
                
                // Kiểm tra xác nhận mật khẩu
                if (!mkMoi.equals(xacNhan)) {
                    response.sendRedirect(request.getContextPath() + "/admin?msg=mat_khau_khong_khop");
                    return;
                }
                
                // Gọi DAO đổi mật khẩu
                TaiKhoanDAO taiKhoanDAO = new TaiKhoanDAO();
                boolean kq = taiKhoanDAO.doiMatKhauAdmin(sdtAdmin, mkCu, mkMoi);
                
                if (kq) {
                    // Đổi thành công thì xóa session bắt đăng nhập lại
                    request.getSession().invalidate();
                    response.sendRedirect(request.getContextPath() + "/login.jsp?msg=doi_mk_thanh_cong");
                } else {
                    // Sai mật khẩu cũ
                    response.sendRedirect(request.getContextPath() + "/admin?msg=sai_mat_khau_cu");
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect(request.getContextPath() + "/admin?msg=loi_he_thong");
            }
        }
    }
}