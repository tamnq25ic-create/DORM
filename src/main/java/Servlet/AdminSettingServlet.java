package Servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.google.gson.Gson;
import entity.TaiKhoan;
import util.HibernateUtil;

@WebServlet("/api/admin/setting")
public class AdminSettingServlet extends HttpServlet {
    private Gson gson = new Gson();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json; charset=UTF-8");
        request.setCharacterEncoding("UTF-8");
        
        String action = request.getParameter("action"); 
        
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            if ("change_pass".equals(action)) {
                // Lấy dữ liệu an toàn
                String maTKStr = request.getParameter("maTK");
                String matKhauCu = request.getParameter("matKhauCu");
                String matKhauMoi = request.getParameter("matKhauMoi");

                // Kiểm tra dữ liệu đầu vào không được null
                if (maTKStr == null || matKhauCu == null || matKhauMoi == null) {
                    response.setStatus(400);
                    response.getWriter().write("{\"error\": \"Thiếu dữ liệu gửi lên!\"}");
                    return;
                }

                int maTK = Integer.parseInt(maTKStr.trim());
                TaiKhoan tk = session.get(TaiKhoan.class, maTK);

                if (tk != null) {
                    // SO SÁNH MẬT KHẨU CŨ
                    if (tk.getMatKhau().equals(matKhauCu)) {
                        tk.setMatKhau(matKhauMoi); 
                        session.update(tk);
                        tx.commit();
                        response.getWriter().write("{\"message\": \"Đổi mật khẩu thành công\"}");
                    } else {
                        // Trả về 400 để Android nhảy vào khối else if (response.code() == 400)
                        response.setStatus(400); 
                        response.getWriter().write("{\"error\": \"Mật khẩu cũ không chính xác!\"}");
                    }
                } else {
                    response.setStatus(404);
                    response.getWriter().write("{\"error\": \"Không tìm thấy tài khoản!\"}");
                }
            } 
            else {
                response.setStatus(400);
                response.getWriter().write("{\"error\": \"Hành động không hợp lệ!\"}");
            }
        } catch (NumberFormatException e) {
            response.setStatus(400);
            response.getWriter().write("{\"error\": \"Mã tài khoản không đúng định dạng số!\"}");
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(500);
            response.getWriter().write("{\"error\": \"Lỗi Server: " + e.getMessage() + "\"}");
        }
    }
}