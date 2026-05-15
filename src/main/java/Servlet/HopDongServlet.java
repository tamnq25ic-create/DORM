package Servlet; // Sếp nhớ giữ nguyên tên package của sếp nha

import com.google.gson.Gson;
import dao.HopDongDAO;
import entity.HopDong;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/api/hopdong")
public class HopDongServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Cấu hình trả về chuẩn JSON có tiếng Việt
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String maTKParam = request.getParameter("maTK");
            HopDongDAO dao = new HopDongDAO();
            List<HopDong> listHopDong;
            
            // TÁCH LOGIC 2 TRƯỜNG HỢP Ở ĐÂY
            if (maTKParam != null && !maTKParam.isEmpty()) {
                // 1. Có maTK: Dành cho User -> Tìm theo mã khách
                int maTK = Integer.parseInt(maTKParam);
                listHopDong = dao.getHopDongByMaKhach(maTK);
            } else {
                // 2. Không có maTK: Dành cho Admin -> Lấy tất cả danh sách
                // (Lưu ý: Nếu hàm lấy tất cả trong DAO của sếp tên khác thì sếp đổi lại chữ getAllHopDong nhé)
                listHopDong = dao.getAllHopDong(); 
            }
            
            // Dùng GSON biến List thành chuỗi JSON
            Gson gson = new Gson();
            String json = gson.toJson(listHopDong);
            
            // Bắn kết quả về cho Android
            response.setStatus(200);
            out.print(json);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(500); // Lỗi server
            out.print("[]");
        } finally {
            out.flush();
        }
    }
}