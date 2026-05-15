package entity;

import javax.persistence.*;

@Entity
@Table(name = "ChiTietHoaDon")
public class ChiTietHoaDon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaCTHD")
    private int maCTHD;

    @Column(name = "LoaiKhoanThu")
    private String loaiKhoanThu;

    // Dùng Integer (chữ I viết hoa) thay vì int để nhỡ database ông cho phép NULL thì nó không bị lỗi
    @Column(name = "ChiSoCu")
    private Integer chiSoCu; 

    @Column(name = "ChiSoMoi")
    private Integer chiSoMoi;

    @Column(name = "SoLuong")
    private double soLuong;

    @Column(name = "DonGia")
    private double donGia;

    @Column(name = "ThanhTien")
    private double thanhTien;

    // === ĐÂY CHÍNH LÀ NƠI MÓC NỐI VỚI HÓA ĐƠN ===
    @ManyToOne
    @JoinColumn(name = "MaHD") // Cột khóa ngoại trong SQL
    private  HoaDon hoaDon;

    public ChiTietHoaDon() {}

    // ==========================================
    // GETTER & SETTER (CÓ CHỨA setHoaDon ĐỂ FIX LỖI)
    // ==========================================

    public int getMaCTHD() {
        return maCTHD;
    }

    public void setMaCTHD(int maCTHD) {
        this.maCTHD = maCTHD;
    }

    public String getLoaiKhoanThu() {
        return loaiKhoanThu;
    }

    public void setLoaiKhoanThu(String loaiKhoanThu) {
        this.loaiKhoanThu = loaiKhoanThu;
    }

    public Integer getChiSoCu() {
        return chiSoCu;
    }

    public void setChiSoCu(Integer chiSoCu) {
        this.chiSoCu = chiSoCu;
    }

    public Integer getChiSoMoi() {
        return chiSoMoi;
    }

    public void setChiSoMoi(Integer chiSoMoi) {
        this.chiSoMoi = chiSoMoi;
    }

    public double getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(double soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(double thanhTien) {
        this.thanhTien = thanhTien;
    }

    // NÓ ĐÂY RỒI! HÀM NÀY SẼ CỨU CÁI LỖI ĐỎ BÊN FILE HOADON
    public  HoaDon getHoaDon() {
        return hoaDon;
    }

    public void setHoaDon(HoaDon hoaDon) {
        this.hoaDon = hoaDon;
    }
}