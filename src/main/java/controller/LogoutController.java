package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout") 
public class LogoutController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Lấy session hiện tại (nếu có)
        HttpSession session = request.getSession(false);
        
        // 2. Nếu session tồn tại (đang đăng nhập) -> Hủy nó đi
        if (session != null) {
            session.invalidate(); 
        }
        
        // 3. Đá người dùng về lại trang chủ
        response.sendRedirect(request.getContextPath() + "/trang-chu"); 
    }
}