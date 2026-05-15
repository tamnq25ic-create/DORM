package entity;

import javax.persistence.*;

@Entity
@Table(name = "TaiKhoan")
public class TaiKhoan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaTK")
    private int maTK;

    @Column(name = "SoDienThoai", length = 15, nullable = false, unique = true)
    private String sdt;

    @Column(name = "MatKhau", length = 50, nullable = false)
    private String matKhau;

    @Column(name = "HoTen", length = 50)
    private String hoTen;

    @Column(name = "VaiTro", length = 20)
    private String vaiTro;

    // --- ĐÂY LÀ CHỖ TUI THÊM VÀO ĐỂ LƯU MÃ PHÒNG GỬI CHO ANDROID ---
    @Transient
    private int maPhong;

    public TaiKhoan() {
    	
    }

    // Getter & Setter tối ưu
    public int getMaTK() { return maTK; }
    public void setMaTK(int maTK) { 
    	this.maTK = maTK; 
    }

    public String getSdt() {
    	return sdt; 
    }
    public void setSdt(String sdt) {
    	this.sdt = sdt; 
    }

    public String getMatKhau() { 
    	return matKhau; 
    }
    public void setMatKhau(String matKhau) {
    	this.matKhau = matKhau; 
    }

    public String getHoTen() {
    	return hoTen; 
    }
    public void setHoTen(String hoTen) { 
    	this.hoTen = hoTen; 
    }

    public String getVaiTro() { 
        // Trả về chữ in hoa và xóa khoảng trắng để Android so sánh chính xác
        return (vaiTro == null) ? "USER" : vaiTro.trim().toUpperCase(); 
    }
    public void setVaiTro(String vaiTro) {
    	this.vaiTro = vaiTro; 
    }

    // --- THÊM GETTER & SETTER CHO MÃ PHÒNG ---
    public int getMaPhong() {
        return maPhong;
    }
    public void setMaPhong(int maPhong) {
        this.maPhong = maPhong;
    }
}