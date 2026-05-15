package Servlet;

import util.HibernateUtil; 
import entity.TinNhan; 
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

@WebServlet("/api/chat")
public class ChatServlet extends HttpServlet {

    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json; charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();
        String maTKStr = request.getParameter("maTK");

        if (maTKStr == null || maTKStr.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"error\": \"Thiếu mã tài khoản\"}");
            return;
        }

        int maTK = Integer.parseInt(maTKStr);

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM TinNhan WHERE maTK = :maTK ORDER BY thoiGian ASC"; 
            Query<TinNhan> query = session.createQuery(hql, TinNhan.class);
            query.setParameter("maTK", maTK);

            List<TinNhan> listMessages = query.getResultList();
            out.print(gson.toJson(listMessages));
            out.flush();

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Lỗi Server: " + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=UTF-8");

        PrintWriter out = response.getWriter();
        
        // 🌟 CẬP NHẬT: Lấy thêm biến isAdmin từ Android bắn lên
        String maTKStr = request.getParameter("maTK");
        String noiDung = request.getParameter("noiDung");
        String isAdminStr = request.getParameter("isAdmin"); 

        if (maTKStr == null || noiDung == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"error\": \"Thiếu dữ liệu\"}");
            return;
        }

        int maTK = Integer.parseInt(maTKStr);
        
        // Mặc định là false (User), nếu gửi lên "true" thì set là Admin
        boolean isAdmin = false;
        if (isAdminStr != null && isAdminStr.equalsIgnoreCase("true")) {
            isAdmin = true;
        }

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            TinNhan newMessage = new TinNhan();
            newMessage.setMaTK(maTK);
            newMessage.setNoiDung(noiDung); 
            newMessage.setAdmin(isAdmin); // 🌟 Gán giá trị Admin hoặc User vào đây
            newMessage.setThoiGian(new java.sql.Timestamp(System.currentTimeMillis()));

            session.save(newMessage);
            transaction.commit();

            out.print("{\"message\": \"Gửi thành công\"}");
            out.flush();

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Lỗi Server: " + e.getMessage() + "\"}");
        }
    }
}