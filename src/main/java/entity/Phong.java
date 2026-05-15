package entity;

import javax.persistence.*;

@Entity
@Table(name = "Phong") // Tên bảng sẽ được tạo trong SQL Server
public class Phong {

    @Id // Đánh dấu đây là Khóa chính (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tự động tăng (Identity)
    @Column(name = "MaPhong")
    private int maPhong;

    @Column(name = "TenPhong", length = 50, nullable = false)
    private String tenPhong;

    @Column(name = "LoaiPhong", length = 50)
    private String loaiPhong;

    @Column(name = "GiaThue")
    private double giaThue;

    @Column(name = "TrangThai", length = 50)
    private String trangThai;

    // --- BẮT BUỘC PHẢI CÓ HÀM TẠO RỖNG CHO HIBERNATE ---
    public Phong() {}

    // --- GETTER VÀ SETTER ---
    public int getMaPhong() { 
    	return maPhong; 
    	}
    public void setMaPhong(int maPhong) {
    	this.maPhong = maPhong; 
    	}

    public String getTenPhong() { 
    	return tenPhong; 
    	}
    public void setTenPhong(String tenPhong) {
    	this.tenPhong = tenPhong;
    	}

    public String getLoaiPhong() {
    	return loaiPhong; 
    	}
    public void setLoaiPhong(String loaiPhong) {
    	this.loaiPhong = loaiPhong; 
    	}

    public double getGiaThue() { 
    	return giaThue; 
    	}
    public void setGiaThue(double giaThue) {
    	this.giaThue = giaThue; 
    	}
    public String getTrangThai() { 
    	return trangThai; 
    	}
    public void setTrangThai(String trangThai) {
    	this.trangThai = trangThai; 
    	}
}