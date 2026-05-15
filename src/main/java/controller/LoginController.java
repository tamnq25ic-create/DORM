package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson; 
import dao.TaiKhoanDAO;
import entity.TaiKhoan;

// 1. CHỈ ĐỊNH CONTROLLER NÀY NHẬN CẢ 2 ĐƯỜNG DẪN
@WebServlet(urlPatterns = {"/login", "/quen-mat-khau"})
public class LoginController extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private Gson gson = new Gson();
    private TaiKhoanDAO taiKhoanDAO = new TaiKhoanDAO(); // Khai báo DAO 1 lần dùng cho cả 2

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Vì giao diện Quên MK làm bằng Modal Popup ngay trên trang Login,
        // Nên dù gọi GET /login hay /quen-mat-khau thì cũng chỉ cần mở 1 file login.jsp
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Fix font tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // Lấy đường dẫn hiện tại xem người dùng đang thao tác chức năng nào
        String path = request.getServletPath();

        // ==========================================
        // CHỨC NĂNG 1: QUÊN MẬT KHẨU
        // ==========================================
        if ("/quen-mat-khau".equals(path)) {
            String sdt = request.getParameter("sdt"); 
            String matKhauMoi = request.getParameter("matKhauMoi"); 

            try {
                if (taiKhoanDAO.kiemTraTonTaiSdt(sdt)) {
                    boolean isUpdated = taiKhoanDAO.capNhatMatKhauMoi(sdt, matKhauMoi);
                    if (isUpdated) {
                        request.setAttribute("successMessage", "Cập nhật mật khẩu thành công! Vui lòng đăng nhập lại.");
                    } else {
                        request.setAttribute("message", "Có lỗi xảy ra trong quá trình cập nhật. Vui lòng thử lại!");
                    }
                } else {
                    request.setAttribute("message", "Số điện thoại không tồn tại trong hệ thống!");
                }
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("message", "Lỗi hệ thống: " + e.getMessage());
            }
            
            // Xong việc thì trả về trang login kèm thông báo, dùng lệnh return để KHÔNG chạy tiếp xuống phần Đăng Nhập
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return; 
        }

        // ==========================================
        // CHỨC NĂNG 2: ĐĂNG NHẬP
        // ==========================================
        if ("/login".equals(path)) {
            String sdtInput = request.getParameter("username"); 
            String matKhauInput = request.getParameter("password");

            TaiKhoan user = taiKhoanDAO.kiemTraDangNhap(sdtInput, matKhauInput);

            // Xử lý App Android
            String acceptHeader = request.getHeader("Accept");
            String userAgent = request.getHeader("User-Agent");
            boolean isAndroidRequest = (acceptHeader != null && acceptHeader.contains("application/json"))
                                    || (userAgent != null && userAgent.toLowerCase().contains("okhttp"));

            if (user != null) {
                if (isAndroidRequest) {
                    String jsonOutput = this.gson.toJson(user);
                    System.out.println("====== JSON TRẢ VỀ CHO ANDROID ======");
                    System.out.println(jsonOutput); 
                    System.out.println("=====================================");

                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().write(jsonOutput);
                } else {
                    HttpSession session = request.getSession();
                    session.setAttribute("userLogined", user);
                    session.setAttribute("role", user.getVaiTro());

                    if ("ADMIN".equalsIgnoreCase(user.getVaiTro())) {
                        response.sendRedirect(request.getContextPath() + "/admin"); 
                    } else {
                        response.sendRedirect(request.getContextPath() + "/trang-chu");
                    }
                }
            } else {
                if (isAndroidRequest) {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); 
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().write("{\"error\": \"Invalid credentials\"}");
                } else {
                    request.setAttribute("error", "Số điện thoại hoặc mật khẩu không chính xác!");
                    request.getRequestDispatcher("/login.jsp").forward(request, response);
                }
            }
        }
    }
}