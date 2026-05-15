package entity; // Sếp đổi lại tên package cho khớp với project của sếp nhé

public class DienNuocRequest {
    private int maPhong;
    private int thang;
    private int nam;
    private int soDienCu;
    private int soDienMoi;
    private int soNuocCu;
    private int soNuocMoi;

    // --- Constructor không tham số (Bắt buộc phải có để Gson nó parse được) ---
    public DienNuocRequest() {
    }

    // --- Getters và Setters ---
    public int getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(int maPhong) {
        this.maPhong = maPhong;
    }

    public int getThang() {
        return thang;
    }

    public void setThang(int thang) {
        this.thang = thang;
    }

    public int getNam() {
        return nam;
    }

    public void setNam(int nam) {
        this.nam = nam;
    }

    public int getSoDienCu() {
        return soDienCu;
    }

    public void setSoDienCu(int soDienCu) {
        this.soDienCu = soDienCu;
    }

    public int getSoDienMoi() {
        return soDienMoi;
    }

    public void setSoDienMoi(int soDienMoi) {
        this.soDienMoi = soDienMoi;
    }

    public int getSoNuocCu() {
        return soNuocCu;
    }

    public void setSoNuocCu(int soNuocCu) {
        this.soNuocCu = soNuocCu;
    }

    public int getSoNuocMoi() {
        return soNuocMoi;
    }

    public void setSoNuocMoi(int soNuocMoi) {
        this.soNuocMoi = soNuocMoi;
    }
}