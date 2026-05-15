package entity;

public class ThongKe {
    
    private double tongDoanhThu;
    private int phongTrong;
    private int khachThue;
    private int hoaDonNo;
    private int suCo;

    // Constructor rỗng (Bắt buộc phải có để các framework/thư viện khởi tạo object)
    public ThongKe() {
    }

    // Constructor đầy đủ tham số để nhét dữ liệu vào cho nhanh
    public ThongKe(double tongDoanhThu, int phongTrong, int khachThue, int hoaDonNo, int suCo) {
        this.tongDoanhThu = tongDoanhThu;
        this.phongTrong = phongTrong;
        this.khachThue = khachThue;
        this.hoaDonNo = hoaDonNo;
        this.suCo = suCo;
    }

    // --- GETTERS VÀ SETTERS ---

    public double getTongDoanhThu() {
        return tongDoanhThu;
    }

    public void setTongDoanhThu(double tongDoanhThu) {
        this.tongDoanhThu = tongDoanhThu;
    }

    public int getPhongTrong() {
        return phongTrong;
    }

    public void setPhongTrong(int phongTrong) {
        this.phongTrong = phongTrong;
    }

    public int getKhachThue() {
        return khachThue;
    }

    public void setKhachThue(int khachThue) {
        this.khachThue = khachThue;
    }

    public int getHoaDonNo() {
        return hoaDonNo;
    }

    public void setHoaDonNo(int hoaDonNo) {
        this.hoaDonNo = hoaDonNo;
    }

    public int getSuCo() {
        return suCo;
    }

    public void setSuCo(int suCo) {
        this.suCo = suCo;
    }
}