<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
		<!DOCTYPE html>
		<html lang="vi">

		<head>
			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">
			<title>Trang Chủ | Premium Dorms</title>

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

				html {
					scroll-behavior: smooth;
				}

				body {
					font-family: 'Montserrat', sans-serif;
					background-color: var(--bg-light);
				}

				/* --- NAVBAR --- */
				.navbar {
					background-color: white;
					box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
					padding: 15px 0;
				}

				.navbar-brand {
					font-weight: 800;
					font-size: 1.5rem;
					color: var(--primary-navy) !important;
					letter-spacing: -1px;
				}

				.navbar-brand span {
					color: var(--accent-cyan);
				}

				.nav-link {
					font-weight: 600;
					color: #64748B !important;
					margin: 0 10px;
					transition: 0.3s;
				}

				.nav-link:hover,
				.nav-link.active {
					color: var(--accent-cyan) !important;
				}

				.btn-login-nav {
					background-color: var(--primary-navy);
					color: white;
					border-radius: 8px;
					font-weight: 700;
					padding: 8px 20px;
					text-decoration: none;
					transition: 0.3s;
				}

				.btn-login-nav:hover {
					background-color: var(--accent-cyan);
					color: var(--primary-navy);
				}

				/* --- HERO SECTION --- */
				.hero {
					background: linear-gradient(rgba(15, 23, 42, 0.8), rgba(15, 23, 42, 0.9)),
						url('https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?ixlib=rb-4.0.3') center/cover;
					padding: 120px 0;
					color: white;
					text-align: center;
				}

				.hero h1 {
					font-weight: 800;
					font-size: 3rem;
					margin-bottom: 20px;
				}

				.hero p {
					font-size: 1.2rem;
					color: #CBD5E1;
					margin-bottom: 30px;
				}

				/* --- ROOM CARDS --- */
				.room-card {
					border: none;
					border-radius: 15px;
					overflow: hidden;
					box-shadow: 0 10px 30px rgba(0, 0, 0, 0.05);
					transition: 0.3s;
					position: relative;
					height: 100%;
				}

				.room-card:hover {
					transform: translateY(-10px);
					box-shadow: 0 15px 35px rgba(0, 0, 0, 0.1);
				}

				.card-img-wrapper {
					position: relative;
				}

				.card-img-top {
					height: 250px;
					object-fit: cover;
				}

				.price-tag {
					position: absolute;
					bottom: -15px;
					right: 20px;
					background-color: var(--accent-cyan);
					color: var(--primary-navy);
					font-weight: 800;
					padding: 8px 20px;
					border-radius: 20px;
					z-index: 2;
				}

				.card-title {
					font-weight: 800;
					color: var(--primary-navy);
					margin-bottom: 10px;
				}

				.btn-detail {
					background-color: var(--primary-navy);
					color: white;
					border-radius: 10px;
					transition: 0.3s;
					border: 2px solid var(--primary-navy);
					text-decoration: none;
					display: block;
					text-align: center;
				}

				.btn-detail:hover {
					background-color: white;
					color: var(--primary-navy);
				}

				/* Cảnh báo phòng đã thuê */
				.room-card.rented .card-img-top {
					filter: grayscale(80%) opacity(0.7);
				}

				.room-card.rented .price-tag {
					background-color: #64748B;
					color: #E2E8F0;
				}

				.room-card.rented .btn-detail {
					background-color: #E2E8F0;
					color: #94A3B8;
					border-color: #E2E8F0;
					pointer-events: none;
				}

				.ribbon-wrapper {
					position: absolute;
					top: 15px;
					left: -10px;
					z-index: 10;
				}

				.ribbon-rented {
					background-color: #EF4444;
					color: white;
					font-weight: 800;
					font-size: 0.85rem;
					padding: 8px 20px;
					border-radius: 0 50px 50px 0;
					text-transform: uppercase;
					box-shadow: 0 4px 6px rgba(0, 0, 0, 0.2);
				}

				/* --- FEATURE BOX --- */
				.feature-box {
					background: white;
					padding: 40px 20px;
					border-radius: 15px;
					text-align: center;
					box-shadow: 0 5px 20px rgba(0, 0, 0, 0.03);
					transition: 0.3s;
					height: 100%;
				}

				.feature-box:hover {
					transform: translateY(-5px);
					border-bottom: 4px solid var(--accent-cyan);
				}

				.feature-box i {
					font-size: 3rem;
					color: var(--primary-navy);
					margin-bottom: 20px;
				}

				footer {
					background-color: var(--primary-navy);
					color: white;
					padding: 30px 0;
					text-align: center;
				}
			</style>
		</head>

		<body>

			<nav class="navbar navbar-expand-lg sticky-top">
				<div class="container">
					<a class="navbar-brand" href="#">PREMIUM<span>DORMS</span></a>
					<div class="collapse navbar-collapse" id="navbarNav">
						<ul class="navbar-nav mx-auto">
							<li class="nav-item"><a class="nav-link active" href="#">Trang Chủ</a></li>
							<li class="nav-item"><a class="nav-link" href="#danh-sach">Danh Sách</a></li>
							<li class="nav-item"><a class="nav-link" href="#tien-ich">Tiện Ích</a></li>
						</ul>
						<a href="login.html" class="btn-login-nav"><i class="fa-solid fa-user me-2"></i>Đăng Nhập</a>
					</div>
				</div>
			</nav>

			<div class="hero">
				<div class="container">
					<h1>Hệ Thống Quản Lý Phòng Trọ</h1>
					<p>Dữ liệu thực tế được cập nhật trực tiếp từ Database của bạn.</p>
				</div>
			</div>

			<div id="danh-sach" class="container my-5 py-5">
				<div class="text-center mb-5">
					<h2 class="fw-bold" style="color: var(--primary-navy);">Danh Sách Phòng Trống</h2>
					<p class="text-muted">Dưới đây là các phòng được lấy từ bảng `Phong` trong SQL Server</p>
				</div>

				<div class="row g-4">
					<c:forEach var="p" items="${danhSachPhong}">
						<div class="col-md-4">
							<div class="card room-card ${p.trangThai == 1 ? 'rented' : ''}">

								<c:if test="${p.trangThai == 1}">
									<div class="ribbon-wrapper">
										<div class="ribbon-rented"><i class="fa-solid fa-lock me-1"></i> Đã Thuê</div>
									</div>
								</c:if>

								<div class="card-img-wrapper">
									<img src="https://images.unsplash.com/photo-1522771731470-ea43222b49ae?ixlib=rb-4.0.3"
										class="card-img-top" alt="Room">
									<span class="price-tag">${p.giaPhong} Triệu</span>
								</div>
								<div class="card-body p-4">
									<h5 class="card-title">${p.tenPhong}</h5>
									<p class="card-text text-muted small">
										<i class="fa-solid fa-vector-square"></i> Diện tích: ${p.dienTich} m² <br>
										<i class="fa-solid fa-info-circle"></i> Loại phòng: ${p.loaiPhong}
									</p>

									<c:choose>
										<c:when test="${p.trangThai == 1}">
											<button class="btn btn-detail w-100 py-2 fw-bold mt-3" disabled>Hết
												Chỗ</button>
										</c:when>
										<c:otherwise>
											<a href="ChiTietPhong?id=${p.maPhong}"
												class="btn btn-detail w-100 py-2 fw-bold mt-3">Xem Chi Tiết</a>
										</c:otherwise>
									</c:choose>
								</div>
							</div>
						</div>
					</c:forEach>
				</div>
			</div>

			<footer>
				<div class="container">
					<h5 class="fw-bold mb-3">PREMIUM DORMS</h5>
					<p class="small text-muted mb-0">© 2026 Hệ thống quản lý phòng trọ thực tế.</p>
				</div>
			</footer>

			<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
		</body>

		</html>