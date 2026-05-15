<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
		<!DOCTYPE html>
		<html lang="vi">

		<head>
			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">
			<title>Đăng Ký Tài Khoản | UIA Premium Dorms</title>

			<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
			<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
			<link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@400;600;700;800&display=swap"
				rel="stylesheet">

			<style>
				:root {
					--primary-navy: #0F172A;
					--accent-cyan: #2DD4BF;
					--bg-light: #F8FAFC;
				}

				body {
					font-family: 'Montserrat', sans-serif;
					background-color: var(--bg-light);
					margin: 0;
					padding: 0;
					overflow-x: hidden;
				}

				/* Bố cục chia đôi màn hình */
				.auth-wrapper {
					display: flex;
					min-height: 100vh;
				}

				/* Nửa trái: Hình ảnh */
				.auth-bg {
					flex: 1;
					background: linear-gradient(rgba(15, 23, 42, 0.4), rgba(15, 23, 42, 0.7)),
						url('https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?ixlib=rb-4.0.3') center/cover;
					display: none;
					position: relative;
				}

				.auth-bg-content {
					position: absolute;
					bottom: 10%;
					left: 10%;
					color: white;
					padding-right: 20px;
				}

				@media (min-width: 992px) {
					.auth-bg {
						display: block;
					}
				}

				/* Nửa phải: Form đăng ký */
				.auth-form-container {
					flex: 1;
					display: flex;
					align-items: center;
					justify-content: center;
					padding: 2rem;
					position: relative;
				}

				.btn-back-home {
					position: absolute;
					top: 20px;
					right: 30px;
					color: #64748B;
					text-decoration: none;
					font-weight: 600;
					transition: 0.3s;
				}

				.btn-back-home:hover {
					color: var(--primary-navy);
				}

				.auth-card {
					width: 100%;
					max-width: 450px;
					background: white;
					padding: 40px;
					border-radius: 20px;
					box-shadow: 0 10px 40px rgba(0, 0, 0, 0.08);
				}

				.auth-logo {
					font-weight: 800;
					font-size: 1.8rem;
					color: var(--primary-navy);
					letter-spacing: -1px;
					text-decoration: none;
				}

				.auth-logo span {
					color: var(--accent-cyan);
				}

				.form-control {
					border-radius: 10px;
					padding: 12px 15px 12px 45px;
					border: 1px solid #E2E8F0;
					background-color: var(--bg-light);
					font-weight: 500;
				}

				.form-control:focus {
					border-color: var(--accent-cyan);
					box-shadow: none;
					background-color: white;
				}

				.input-group-icon {
					position: relative;
					margin-bottom: 20px;
				}

				.input-group-icon i {
					position: absolute;
					left: 15px;
					top: 50%;
					transform: translateY(-50%);
					color: #94A3B8;
					font-size: 1.1rem;
					z-index: 10;
				}

				.btn-auth {
					background-color: var(--primary-navy);
					color: white;
					border-radius: 10px;
					font-weight: 700;
					padding: 12px;
					transition: 0.3s;
					border: 2px solid var(--primary-navy);
				}

				.btn-auth:hover {
					background-color: white;
					color: var(--primary-navy);
				}

				.auth-links a {
					color: var(--accent-cyan);
					font-weight: 700;
					text-decoration: none;
					transition: 0.3s;
				}

				.auth-links a:hover {
					color: var(--primary-navy);
				}
			</style>
		</head>

		<body>

			<div class="auth-wrapper">
				<div class="auth-bg">
					<div class="auth-bg-content">
						<h1 class="fw-bold mb-3" style="font-size: 3rem;">Bắt đầu hành trình mới</h1>
						<p class="fs-5 text-light opacity-75">Gia nhập cộng đồng UIA Dorms ngay hôm nay để trải nghiệm
							không gian sống tiện nghi và đẳng cấp.</p>
					</div>
				</div>

				<div class="auth-form-container">
					<a href="trang-chu" class="btn-back-home"><i class="fa-solid fa-house me-2"></i>Về Trang Chủ</a>

					<div class="auth-card">
						<div class="text-center mb-4">
							<a href="trang-chu" class="auth-logo mb-2 d-block">UIA<span> DORMS</span></a>
							<h4 class="fw-bold text-dark mt-4">Tạo Tài Khoản</h4>
							<p class="text-muted small">Điền thông tin của bạn để tiếp tục</p>
						</div>

						<c:if test="${not empty message}">
							<div class="alert alert-danger small py-2 mb-3 text-start" role="alert">
								<i class="fa-solid fa-circle-exclamation me-1"></i> ${message}
							</div>
						</c:if>

						<form action="register" method="POST">
							<div class="input-group-icon">
								<i class="fa-regular fa-user"></i>
								<input type="text" name="hoTen" class="form-control" placeholder="Họ và tên" required>
							</div>

							<div class="input-group-icon">
								<i class="fa-solid fa-phone"></i>
								<input type="tel" name="soDienThoai" class="form-control" placeholder="Số điện thoại"
									required>
							</div>

							<div class="input-group-icon">
								<i class="fa-solid fa-lock"></i>
								<input type="password" name="matKhau" class="form-control" placeholder="Mật khẩu"
									required>
							</div>

							<div class="input-group-icon mb-3">
								<i class="fa-solid fa-shield-check"></i>
								<input type="password" name="xacNhanMatKhau" class="form-control"
									placeholder="Xác nhận mật khẩu" required>
							</div>

							<div class="form-check mb-4">
								<input class="form-check-input" type="checkbox" id="termsCheck" required>
								<label class="form-check-label small text-muted" for="termsCheck">
									Tôi đồng ý với các <a href="#"
										style="color: var(--accent-cyan); text-decoration: none; font-weight: 600;">Điều
										khoản dịch vụ</a> và <a href="#"
										style="color: var(--accent-cyan); text-decoration: none; font-weight: 600;">Chính
										sách bảo mật</a>.
								</label>
							</div>

							<button type="submit" class="btn btn-auth w-100">ĐĂNG KÝ NGAY</button>
						</form>

						<div class="text-center mt-4 auth-links small">
							<span class="text-muted">Đã có tài khoản? </span>
							<a href="login">Đăng nhập tại đây</a>
						</div>
					</div>
				</div>
			</div>

			<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
		</body>

		</html>