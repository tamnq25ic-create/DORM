package entity;

import com.google.gson.annotations.SerializedName;
import javax.persistence.*; // Hoặc jakarta.persistence.* tùy phiên bản Hibernate của ông
import java.sql.Timestamp;

@Entity
@Table(name = "TinNhan")
public class TinNhan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaTinNhan")
    @SerializedName("MaTinNhan")
    private int maTinNhan;

    @Column(name = "MaTK")
    @SerializedName("MaTK")
    private int maTK;

    @Column(name = "NoiDung", columnDefinition = "NVARCHAR(MAX)")
    @SerializedName("NoiDung")
    private String noiDung;

    @Column(name = "ThoiGian")
    @SerializedName("ThoiGian")
    private Timestamp thoiGian; // Hibernate chuộng dùng Timestamp hoặc Date cho ngày tháng

    @Column(name = "IsAdmin")
    @SerializedName("IsAdmin")
    private boolean isAdmin;

    // Constructor rỗng (BẮT BUỘC phải có cho Hibernate)
    public TinNhan() {
    }

    // Các hàm Getter/Setter
    public int getMaTinNhan() { return maTinNhan; }
    public void setMaTinNhan(int maTinNhan) { this.maTinNhan = maTinNhan; }

    public int getMaTK() { return maTK; }
    public void setMaTK(int maTK) { this.maTK = maTK; }

    public String getNoiDung() { return noiDung; }
    public void setNoiDung(String noiDung) { this.noiDung = noiDung; }

    public Timestamp getThoiGian() { return thoiGian; }
    public void setThoiGian(Timestamp thoiGian) { this.thoiGian = thoiGian; }

    public boolean isAdmin() { return isAdmin; }
    public void setAdmin(boolean admin) { isAdmin = admin; }
}
