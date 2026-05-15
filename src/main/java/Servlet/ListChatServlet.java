package Servlet;

import util.HibernateUtil;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Session;

@WebServlet("/api/chat/list")
public class ListChatServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json; charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            
            // 1. Lấy danh sách MaTK duy nhất từ bảng TinNhan
            String hqlIds = "SELECT DISTINCT t.maTK FROM TinNhan t";
            List<Integer> listUserIds = session.createQuery(hqlIds, Integer.class).list();
            
            List<Map<String, Object>> listChatUsers = new ArrayList<>();
            
            if (listUserIds != null && !listUserIds.isEmpty()) {
                // 2. Truy vấn HQL nối 3 Class: KhachThue, TaiKhoan, Phong
                // Lưu ý: Tên biến (maKhach, taiKhoan, phong, tenPhong) phải khớp với các file .java (Entity) của sếp
                String hqlUser = "SELECT kt.maKhach, kt.tenKhach, p.tenPhong " +
                                 "FROM KhachThue kt " +
                                 "JOIN kt.phong p " + 
                                 "WHERE kt.maKhach IN (:ids)";
                
                List<Object[]> users = session.createQuery(hqlUser, Object[].class)
                                              .setParameterList("ids", listUserIds)
                                              .list();
                
                for (Object[] row : users) {
                    Map<String, Object> user = new HashMap<>();
                    
                    // row[0]: MaTK, row[1]: TenKhach, row[2]: TenPhong
                    user.put("MaTK", row[0]); 
                    user.put("TenKhach", row[1] != null ? row[1].toString() : "Khách ẩn danh");
                    user.put("TenPhong", row[2] != null ? row[2].toString() : "N/A");
                    
                    // Các trường dummy để Android ChatMessage parse không lỗi
                    user.put("MaTinNhan", 0);
                    user.put("NoiDung", "");
                    user.put("ImageUrl", "");
                    user.put("ThoiGian", "");
                    user.put("IsAdmin", false);
                    
                    listChatUsers.add(user);
                }
            }
            
            out.print(new Gson().toJson(listChatUsers));
            out.flush();
            
        } catch (Exception e) {
            response.setStatus(500);
            out.print("{\"error\": \"" + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
}