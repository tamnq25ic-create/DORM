package Servlet;


import dao.HopDongDAO;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Chỗ này phải khớp với cái link gọi API bên Retrofit (Android)
@WebServlet("/api/hopdong/delete") 
public class DeleteHopDongServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private HopDongDAO hopDongDAO;

    public void init() {
        hopDongDAO = new HopDongDAO();
    }

    // Nếu bên Android sếp xài @POST thì dùng doPost, nếu xài @DELETE thì dùng doDelete
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Trả về dữ liệu kiểu JSON/Text cho Android dễ đọc
        response.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            // Lấy mã hợp đồng từ Android gửi lên
            String maHopDongStr = request.getParameter("maHopDong");
            
            if (maHopDongStr != null && !maHopDongStr.isEmpty()) {
                int maHD = Integer.parseInt(maHopDongStr);
                
                // GỌI XUỐNG DATABASE ĐỂ XÓA (Nó sẽ xóa HĐ + đổi phòng thành "Trống")
                boolean isDeleted = hopDongDAO.deleteHopDong(maHD);
                
                if (isDeleted) {
                    // Báo về cho Android: "thanh cong" (Hoặc gửi JSON)
                    response.setStatus(HttpServletResponse.SC_OK);
                    out.print("thanh cong");
                } else {
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    out.print("that bai");
                }
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("thieu du lieu");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("loi server");
        } finally {
            out.close();
        }
    }
}
