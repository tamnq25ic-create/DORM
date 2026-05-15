package Servlet;

import com.google.gson.Gson;
import dao.HoaDonDAO;
import entity.HoaDon;
import entity.ChiTietHoaDon;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/api/diennuoc") 
public class DienNuocServlet extends HttpServlet {
    private HoaDonDAO hoaDonDAO = new HoaDonDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Setup tiếng Việt và kiểu dữ liệu JSON
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();
        Gson gson = new Gson();

        try {
            String maPhongStr = request.getParameter("maPhong");
            
            if (maPhongStr != null && !maPhongStr.isEmpty()) {
                int maPhong = Integer.parseInt(maPhongStr);
                
                // Lấy danh sách hóa đơn từ Database
                List<HoaDon> listHoaDon = hoaDonDAO.getHoaDonByMaPhong(maPhong);

                if (listHoaDon != null) {
                    // Tạo List bọc Map để chống lỗi vòng lặp Hibernate
                    List<Map<String, Object>> resultList = new ArrayList<>();

                    for (HoaDon hd : listHoaDon) {
                        Map<String, Object> hdMap = new HashMap<>();
                        hdMap.put("maHD", hd.getMaHD());
                        hdMap.put("kyThanhToan", hd.getKyThanhToan());
                        hdMap.put("tongTien", hd.getTongTien());
                        hdMap.put("trangThai", hd.getTrangThai());

                        // Lấy List chi tiết dùng chuẩn hàm getDanhSachChiTiet() của ông
                        List<ChiTietHoaDon> listChiTiet = hd.getDanhSachChiTiet(); 

                        List<Map<String, Object>> ctListMap = new ArrayList<>();
                        if (listChiTiet != null) {
                            for (ChiTietHoaDon ct : listChiTiet) {
                                Map<String, Object> ctMap = new HashMap<>();
                                ctMap.put("loaiKhoanThu", ct.getLoaiKhoanThu());
                                ctMap.put("chiSoCu", ct.getChiSoCu());
                                ctMap.put("chiSoMoi", ct.getChiSoMoi());
                                ctMap.put("soLuong", ct.getSoLuong());
                                ctMap.put("donGia", ct.getDonGia());
                                ctMap.put("thanhTien", ct.getThanhTien());
                                ctListMap.add(ctMap);
                            }
                        }
                        
                        // Đóng gói mảng chi tiết vào hóa đơn
                        hdMap.put("chiTietHoaDon", ctListMap); 
                        resultList.add(hdMap);
                    }

                    response.setStatus(HttpServletResponse.SC_OK);
                    out.print(gson.toJson(resultList)); 
                } else {
                    out.print("[]");
                }
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST); 
                out.print("[]");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); 
            out.print("[]"); 
        } finally {
            out.flush();
            out.close();
        }
    }
}