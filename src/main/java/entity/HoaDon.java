package entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "HoaDon")
public class HoaDon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaHD")
    private int maHD;

    @Column(name = "KyThanhToan", length = 30)
    private String kyThanhToan;

    @Column(name = "NgayLap", length = 50)
    private String ngayLap;

    @Column(name = "HanChot", length = 50)
    private String hanChot;

    @Column(name = "TongTien")
    private double tongTien;

    @Column(name = "TrangThai", length = 30)
    private String trangThai;

    @Column(name = "NgayThanhToan", length = 50)
    private String ngayThanhToan;

    @Column(name = "PhuongThucTT", length = 50)
    private String phuongThucTT;

    @Column(name = "MaGiaoDich", length = 50)
    private String maGiaoDich;

    @ManyToOne
    @JoinColumn(name = "MaPhong")
    private Phong phong;

    @ManyToOne
    @JoinColumn(name = "MaHopDong") 
    private HopDong hopDong;

    @OneToMany(mappedBy = "hoaDon", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ChiTietHoaDon> danhSachChiTiet = new ArrayList<>();

    public HoaDon() {}

    public void addChiTiet(ChiTietHoaDon ct) {
        danhSachChiTiet.add(ct);
        ct.setHoaDon(this); 
    }

    // === GETTER & SETTER (Sếp tự generate thêm cho mấy cột mới nhé) ===
    public int getMaHD() { return maHD; }
    public void setMaHD(int maHD) { this.maHD = maHD; }
    public String getKyThanhToan() { return kyThanhToan; }
    public void setKyThanhToan(String kyThanhToan) { this.kyThanhToan = kyThanhToan; }
    public String getNgayLap() { return ngayLap; }
    public void setNgayLap(String ngayLap) { this.ngayLap = ngayLap; }
    public String getHanChot() { return hanChot; }
    public void setHanChot(String hanChot) { this.hanChot = hanChot; }
    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public String getNgayThanhToan() { return ngayThanhToan; }
    public void setNgayThanhToan(String ngayThanhToan) { this.ngayThanhToan = ngayThanhToan; }
    public String getPhuongThucTT() { return phuongThucTT; }
    public void setPhuongThucTT(String phuongThucTT) { this.phuongThucTT = phuongThucTT; }
    public String getMaGiaoDich() { return maGiaoDich; }
    public void setMaGiaoDich(String maGiaoDich) { this.maGiaoDich = maGiaoDich; }
    public Phong getPhong() { return phong; }
    public void setPhong(Phong phong) { this.phong = phong; }
    public HopDong getHopDong() { return hopDong; }
    public void setHopDong(HopDong hopDong) { this.hopDong = hopDong; }
    public List<ChiTietHoaDon> getDanhSachChiTiet() { return danhSachChiTiet; }
    public void setDanhSachChiTiet(List<ChiTietHoaDon> danhSachChiTiet) { this.danhSachChiTiet = danhSachChiTiet; }
}