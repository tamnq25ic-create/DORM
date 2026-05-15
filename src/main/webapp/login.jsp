<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng Nhập | UIA Premium Dorms</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@400;600;700;800&display=swap" rel="stylesheet">

    <style>
        body {
            font-family: 'Montserrat', sans-serif;
            background: linear-gradient(rgba(15, 23, 42, 0.8), rgba(15, 23, 42, 0.9)),
                url('https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?ixlib=rb-4.0.3') center/cover;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .login-card {
            background: rgba(255, 255, 255, 0.95);
            backdrop-filter: blur(10px);
            padding: 40px;
            border-radius: 20px;
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2);
            width: 100%;
            max-width: 400px;
            text-align: center;
        }

        .brand {
            font-weight: 800;
            font-size: 1.8rem;
            color: #0F172A;
            margin-bottom: 30px;
            letter-spacing: -1px;
        }

        .brand span {
            color: #2DD4BF;
        }

        .form-floating>.form-control {
            border-radius: 12px;
            border: 1px solid #E2E8F0;
        }

        .form-floating>.form-control:focus {
            box-shadow: 0 0 0 3px rgba(45, 212, 191, 0.2);
            border-color: #2DD4BF;
        }

        .btn-login {
            background-color: #0F172A;
            color: white;
            border-radius: 12px;
            padding: 12px;
            font-weight: 700;
            font-size: 1.1rem;
            width: 100%;
            transition: 0.3s;
            margin-top: 10px;
            border: none;
        }

        .btn-login:hover {
            background-color: #2DD4BF;
            color: #0F172A;
            transform: translateY(-2px);
        }
    </style>
</head>

<body>

    <div class="login-card">
        <div class="brand">UIA<span> DORMS</span></div>
        <h5 class="fw-bold mb-4" style="color: #334155;">Đăng Nhập Hệ Thống</h5>

        <c:if test="${not empty message}">
            <div class="alert alert-danger small py-2 mb-3 text-start" role="alert">
                <i class="fa-solid fa-circle-exclamation me-1"></i> ${message}
            </div>
        </c:if>

        <c:if test="${not empty successMessage}">
            <div class="alert alert-success small py-2 mb-3 text-start" role="alert">
                <i class="fa-solid fa-circle-check me-1"></i> ${successMessage}
            </div>
        </c:if>

        <form action="login" method="POST">
            <div class="form-floating mb-3">
                <input type="text" class="form-control" id="username" name="username" placeholder="Tên đăng nhập" required>
                <label for="username"><i class="fa-solid fa-user text-muted"></i> Tên đăng nhập</label>
            </div>

            <div class="form-floating mb-3">
                <input type="password" class="form-control" id="password" name="password" placeholder="Mật khẩu" required>
                <label for="password"><i class="fa-solid fa-lock text-muted"></i> Mật khẩu</label>
            </div>

            <div class="d-flex justify-content-between align-items-center mb-4 small">
                <div class="form-check">
                    <input class="form-check-input" type="checkbox" id="rememberMe">
                    <label class="form-check-label text-muted" for="rememberMe">Nhớ mật khẩu</label>
                </div>
                <a href="#" data-bs-toggle="modal" data-bs-target="#forgotPasswordModal" style="color: #2DD4BF; text-decoration: none; font-weight: 600;">Quên mật khẩu?</a>
            </div>

            <button type="submit" class="btn btn-login">ĐĂNG NHẬP</button>
        </form>

        <div class="text-center mt-3 small">
            <span class="text-muted">Chưa có tài khoản? </span>
            <a href="register" style="color: #2DD4BF; font-weight: 700; text-decoration: none;">Đăng ký tại đây</a>
        </div>

        <div class="text-center mt-4 small">
            <a href="trang-chu" class="text-muted" style="text-decoration: none;">
                <i class="fa-solid fa-arrow-left me-1"></i> Quay lại trang chủ
            </a>
        </div>
    </div>

    <div class="modal fade" id="forgotPasswordModal" tabindex="-1" aria-labelledby="forgotPasswordModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header border-0 pb-0">
                    <h5 class="modal-title fw-bold" id="forgotPasswordModalLabel" style="color: #0F172A;">Khôi Phục Mật Khẩu</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body text-start pt-3">
                    <p class="text-muted small mb-4">Vui lòng nhập số điện thoại đã đăng ký để thiết lập lại mật khẩu mới.</p>
                    <form action="quen-mat-khau" method="POST">
                        <div class="form-floating mb-3">
                            <input type="text" class="form-control" id="sdtQuenMk" name="sdt" placeholder="Số điện thoại" required>
                            <label for="sdtQuenMk"><i class="fa-solid fa-phone text-muted"></i> Số điện thoại</label>
                        </div>
                        <div class="form-floating mb-3">
                            <input type="password" class="form-control" id="mkMoi" name="matKhauMoi" placeholder="Mật khẩu mới" required>
                            <label for="mkMoi"><i class="fa-solid fa-key text-muted"></i> Mật khẩu mới</label>
                        </div>
                        <button type="submit" class="btn btn-login w-100 mt-2">CẬP NHẬT MẬT KHẨU</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>