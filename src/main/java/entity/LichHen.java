package entity;

import javax.persistence.*;

@Entity
@Table(name = "LichHen")
public class LichHen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaHen") // Khớp với DB
    private int maHen;

    @Column(name = "TenKhach") // Khớp với DB (nvarchar)
    private String tenKhach;

    @Column(name = "SoDienThoai") // TRƯỚC ĐÓ SAI Ở ĐÂY: DB là SoDienThoai, biến là sdt
    private String sdt;

    @Column(name = "NgayHen") // Khớp với DB (varchar)
    private String ngayHen;

    @Column(name = "TrangThai") // Khớp với DB (nvarchar)
    private String trangThai;

    @ManyToOne
    @JoinColumn(name = "MaPhong") // Khớp với cột khóa ngoại trong DB
    private Phong phong;

    public LichHen() {}

    // Getter & Setter (Giữ nguyên luồng của sếp để Controller không bị lỗi)
    public int getMaHen() {
        return maHen; 
    }
    public void setMaHen(int maHen) { 
        this.maHen = maHen; 
    }
    public String getTenKhach() {
        return tenKhach; 
    }
    public void setTenKhach(String tenKhach) { 
        this.tenKhach = tenKhach; 
    }
    public String getSdt() { 
        return sdt; 
    }
    public void setSdt(String sdt) {
        this.sdt = sdt; 
    }
    public String getNgayHen() { 
        return ngayHen; 
    }
    public void setNgayHen(String ngayHen) {
        this.ngayHen = ngayHen; 
    }
    public String getTrangThai() { 
        return trangThai; 
    }
    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
    public Phong getPhong() { 
        return phong; 
    }
    public void setPhong(Phong phong) {
        this.phong = phong; 
    }
}