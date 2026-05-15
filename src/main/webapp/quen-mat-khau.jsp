<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
		<!DOCTYPE html>
		<html lang="vi">

		<head>
			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">
			<title>Quên Mật Khẩu | UIA Premium Dorms</title>

			<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
			<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
			<link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@400;600;700;800&display=swap"
				rel="stylesheet">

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
					margin-bottom: 20px;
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

				.btn-reset {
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

				.btn-reset:hover {
					background-color: #2DD4BF;
					color: #0F172A;
					transform: translateY(-2px);
				}
			</style>
		</head>

		<body>

			<div class="login-card">
				<div class="brand">UIA<span> DORMS</span></div>
				<h5 class="fw-bold mb-2" style="color: #334155;">Khôi Phục Mật Khẩu</h5>
				<p class="text-muted small mb-4">Vui lòng nhập Số điện thoại đã đăng ký để hệ thống cấp lại mật khẩu cho
					bạn.</p>

				<c:if test="${not empty message}">
					<div class="alert alert-info small py-2 mb-3 text-start" role="alert">
						<i class="fa-solid fa-circle-info me-1"></i> ${message}
					</div>
				</c:if>

				<form action="quen-mat-khau" method="POST">
					<div class="form-floating mb-4">
						<input type="tel" class="form-control" id="soDienThoai" name="soDienThoai"
							placeholder="Số điện thoại" required>
						<label for="soDienThoai"><i class="fa-solid fa-phone text-muted"></i> Số điện thoại</label>
					</div>

					<button type="submit" class="btn btn-reset">GỬI YÊU CẦU</button>
				</form>

				<div class="text-center mt-4 small">
					<span class="text-muted">Nhớ ra mật khẩu rồi? </span>
					<a href="login" style="color: #2DD4BF; font-weight: 700; text-decoration: none;">Đăng nhập ngay</a>
				</div>

				<div class="text-center mt-4 small">
					<a href="trang-chu" class="text-muted" style="text-decoration: none;">
						<i class="fa-solid fa-arrow-left me-1"></i> Quay lại trang chủ
					</a>
				</div>
			</div>

			<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
		</body>

		</html>