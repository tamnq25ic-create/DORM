package entity;

import java.sql.Timestamp;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SuaChua")
public class SuaChua {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaSC")
    private int maSC;

    @Column(name = "MaTK")
    private int maTK;

    @Column(name = "TieuDe", columnDefinition = "nvarchar(255)")
    private String tieuDe;

    @Column(name = "NoiDung", columnDefinition = "nvarchar(MAX)")
    private String noiDung;

    @Column(name = "TrangThai", columnDefinition = "nvarchar(50)")
    private String trangThai; 

    @Column(name = "NgayBao")
    private Timestamp ngayBao;

    public SuaChua() {
    }

    // Getters và Setters
    public int getMaSC() { return maSC; }
    public void setMaSC(int maSC) { this.maSC = maSC; }

    public int getMaTK() { return maTK; }
    public void setMaTK(int maTK) { this.maTK = maTK; }

    public String getTieuDe() { return tieuDe; }
    public void setTieuDe(String tieuDe) { this.tieuDe = tieuDe; }

    public String getNoiDung() { return noiDung; }
    public void setNoiDung(String noiDung) { this.noiDung = noiDung; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

    public Timestamp getNgayBao() { return ngayBao; }
    public void setNgayBao(Timestamp ngayBao) { this.ngayBao = ngayBao; }
}