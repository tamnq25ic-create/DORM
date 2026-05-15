package Servlet;

import util.HibernateUtil;
import entity.SuaChua;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

@WebServlet("/api/sua-chua")
public class SuaChuaServlet extends HttpServlet {
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json; charset=UTF-8");
        request.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        
        String maTKStr = request.getParameter("maTK");

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql;
            Query<SuaChua> query;

            // CHỖ NÀY QUAN TRỌNG: Nếu maTKStr trống thì lấy HẾT (dành cho Admin)
            if (maTKStr == null || maTKStr.trim().isEmpty() || maTKStr.equals("0")) {
                hql = "FROM SuaChua ORDER BY maSC DESC";
                query = session.createQuery(hql, SuaChua.class);
            } else {
                // Nếu có maTK thì lọc theo tài khoản (dành cho User)
                hql = "FROM SuaChua WHERE maTK = :maTK ORDER BY maSC DESC";
                query = session.createQuery(hql, SuaChua.class);
                query.setParameter("maTK", Integer.parseInt(maTKStr.trim()));
            }

            List<SuaChua> list = query.getResultList();
            out.print(gson.toJson(list));
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(500);
            out.print("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Luôn đặt cái này lên đầu để tránh lỗi font tiếng Việt (nvarchar)
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        // Lấy dữ liệu từ Android (maTK, tieuDe, moTa)
        String maTKStr = request.getParameter("maTK");
        String tieuDe = request.getParameter("tieuDe");
        String moTa = request.getParameter("moTa"); 

        // Kiểm tra kỹ dữ liệu đầu vào
        if (maTKStr == null || tieuDe == null || moTa == null || maTKStr.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // 400
            out.print("{\"error\": \"Dữ liệu gửi lên không hợp lệ hoặc bị thiếu\"}");
            return;
        }

        Transaction tx = null;
        // Sử dụng try-with-resources để tự động đóng session
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            
            SuaChua sc = new SuaChua();
            // Ép kiểu maTK về int an toàn
            sc.setMaTK(Integer.parseInt(maTKStr.trim()));
            sc.setTieuDe(tieuDe);
            sc.setNoiDung(moTa); 
            sc.setTrangThai("Chờ xử lý"); // Tiếng Việt có dấu chuẩn nvarchar
            sc.setNgayBao(new java.sql.Timestamp(System.currentTimeMillis()));

            // Lưu vào DB
            session.save(sc);
            
            tx.commit();
            // Trả về JSON để Android dễ xử lý
            out.print("{\"status\": \"success\", \"message\": \"Gửi báo cáo thành công\"}");
            
        } catch (NumberFormatException e) {
            if (tx != null) tx.rollback();
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"error\": \"Định dạng mã tài khoản không đúng\"}");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Lỗi lưu vào Database: " + e.getMessage() + "\"}");
        }
    }
}