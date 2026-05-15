package entity;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "HopDong")
public class HopDong {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaHopDong")
    private int maHopDong;

    // Quan hệ n-1: Nhiều hợp đồng có thể thuộc về 1 khách thuê (nếu họ thuê nhiều lần)
    @ManyToOne
    @JoinColumn(name = "MaKhach")
    private KhachThue khachThue;

    // Quan hệ n-1: 1 phòng có thể có nhiều bản ghi hợp đồng qua các năm
    @ManyToOne
    @JoinColumn(name = "MaPhong")
    private Phong phong;

    @Column(name = "NgayKy")
    @Temporal(TemporalType.DATE)
    private Date ngayKy;

    // ==========================================
    // CỘT MỚI: NGÀY VÀO Ở
    // ==========================================
    @Column(name = "NgayVaoO")
    @Temporal(TemporalType.DATE)
    private Date ngayVaoO;

    @Column(name = "NgayHetHan")
    @Temporal(TemporalType.DATE)
    private Date ngayHetHan;

    @Column(name = "TienCoc")
    private double tienCoc;

    @Column(name = "TrangThai", columnDefinition = "NVARCHAR(50)")
    private String trangThai;

    // ================= CONSTRUCTORS =================
    public HopDong() {
    }

    // Đã cập nhật tham số ngayVaoO vào Constructor
    public HopDong(KhachThue khachThue, Phong phong, Date ngayKy, Date ngayVaoO, Date ngayHetHan, double tienCoc, String trangThai) {
        this.khachThue = khachThue;
        this.phong = phong;
        this.ngayKy = ngayKy;
        this.ngayVaoO = ngayVaoO;
        this.ngayHetHan = ngayHetHan;
        this.tienCoc = tienCoc;
        this.trangThai = trangThai;
    }

    // ================= GETTERS & SETTERS =================
    public int getMaHopDong() {
        return maHopDong;
    }

    public void setMaHopDong(int maHopDong) {
        this.maHopDong = maHopDong;
    }

    public KhachThue getKhachThue() {
        return khachThue;
    }

    public void setKhachThue(KhachThue khachThue) {
        this.khachThue = khachThue;
    }

    public Phong getPhong() {
        return phong;
    }

    public void setPhong(Phong phong) {
        this.phong = phong;
    }

    public Date getNgayKy() {
        return ngayKy;
    }

    public void setNgayKy(Date ngayKy) {
        this.ngayKy = ngayKy;
    }

    // ==========================================
    // GETTER & SETTER CHO NGÀY VÀO Ở
    // ==========================================
    public Date getNgayVaoO() {
        return ngayVaoO;
    }

    public void setNgayVaoO(Date ngayVaoO) {
        this.ngayVaoO = ngayVaoO;
    }

    public Date getNgayHetHan() {
        return ngayHetHan;
    }

    public void setNgayHetHan(Date ngayHetHan) {
        this.ngayHetHan = ngayHetHan;
    }

    public double getTienCoc() {
        return tienCoc;
    }

    public void setTienCoc(double tienCoc) {
        this.tienCoc = tienCoc;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
}