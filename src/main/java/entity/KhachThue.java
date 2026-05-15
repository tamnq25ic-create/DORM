	package entity;
	
	import javax.persistence.*;
	
	@Entity
	@Table(name = "KhachThue")
	public class KhachThue {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "MaKhach")
	    private int maKhach;
	
	    @Column(name = "TenKhach", length = 50, nullable = false)
	    private String tenKhach;
	
	    @Column(name = "SoDienThoai", length = 15)
	    private String sdt;
	
	    @Column(name = "CCCD", length = 20)
	    private String cccd;
	
	    @Column(name = "NgayChuyenVao", length = 20)
	    private String ngayChuyenVao;
	
	    // Liên kết N-1 với bảng Phong (Nhiều khách có thể ở 1 phòng, hoặc 1 phòng có người đại diện)
	    @ManyToOne
	    @JoinColumn(name = "MaPhong")
	    private Phong phong;
	
	    public KhachThue() {}
	
	    // Getter & Setter
	    public int getMaKhach() {
	    	return maKhach; }
	    public void setMaKhach(int maKhach) { 
	    	this.maKhach = maKhach;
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
	    public String getCccd() { 
	    	return cccd; 
	    	}
	    public void setCccd(String cccd) {
	    	this.cccd = cccd;
	    	}
	    public String getNgayChuyenVao() {
	    	return ngayChuyenVao; 
	    	}
	    public void setNgayChuyenVao(String ngayChuyenVao) {
	    	this.ngayChuyenVao = ngayChuyenVao;
	    	}
	    public Phong getPhong() {
	    	return phong; 
	    	}
	    public void setPhong(Phong phong) { 
	    	this.phong = phong; 
	    	}
	}