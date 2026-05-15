<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
		<!DOCTYPE html>
		<html lang="vi">

		<head>
			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">
			<title>Danh Sách Phòng | Premium Dorms</title>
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
				}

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

				.page-header {
					background: var(--primary-navy);
					color: white;
					padding: 60px 0 40px;
					text-align: center;
				}

				.filter-card {
					background: white;
					border-radius: 15px;
					padding: 20px;
					box-shadow: 0 5px 20px rgba(0, 0, 0, 0.05);
					margin-top: -30px;
					position: relative;
					z-index: 10;
				}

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

				.amenity-icon {
					color: #64748B;
					font-weight: 600;
					font-size: 0.85rem;
				}

				.btn-detail {
					background-color: var(--primary-navy);
					color: white;
					border-radius: 10px;
					transition: 0.3s;
					border: 2px solid var(--primary-navy);
				}

				.btn-detail:hover {
					background-color: white;
					color: var(--primary-navy);
				}

				.pagination .page-link {
					color: var(--primary-navy);
					font-weight: 600;
					border: none;
					margin: 0 5px;
					border-radius: 8px;
				}

				.pagination .page-item.active .page-link {
					background-color: var(--accent-cyan);
					color: var(--primary-navy);
				}
			</style>
		</head>

		<body>

			<nav class="navbar navbar-expand-lg sticky-top">
				<div class="container">
					<a class="navbar-brand" href="trang-chu">PREMIUM<span>DORMS</span></a>
					<div class="collapse navbar-collapse" id="navbarNav">
						<ul class="navbar-nav mx-auto">
							<li class="nav-item"><a class="nav-link" href="trang-chu">Trang Chủ</a></li>
							<li class="nav-item"><a class="nav-link active" href="danh-sach">Danh Sách Phòng</a></li>
						</ul>
						<a href="login" class="btn-login-nav"><i class="fa-solid fa-user me-2"></i>Đăng Nhập</a>
					</div>
				</div>
			</nav>

			<div class="page-header">
				<h2 class="fw-bold">Khám Phá Toàn Bộ Phòng</h2>
				<p class="text-muted">Hơn 50+ không gian sống lý tưởng đang chờ bạn</p>
			</div>

			<div class="container">
				<div class="filter-card mb-5">
					<form action="danh-sach" method="GET" class="row g-3">
						<div class="col-md-3">
							<select name="khuVuc" class="form-select border-0 bg-light">
								<option selected value="">Chọn Khu Vực</option>
								<option value="Quận 1">Quận 1</option>
								<option value="Quận 3">Quận 3</option>
								<option value="Quận 10">Quận 10</option>
							</select>
						</div>
						<div class="col-md-3">
							<select name="khoangGia" class="form-select border-0 bg-light">
								<option selected value="">Khoảng Giá</option>
								<option value="1">Dưới 3 Triệu</option>
								<option value="2">3 - 5 Triệu</option>
								<option value="3">Trên 5 Triệu</option>
							</select>
						</div>
						<div class="col-md-4">
							<input type="text" name="txtSearch" class="form-control border-0 bg-light"
								placeholder="Nhập tên phòng...">
						</div>
						<div class="col-md-2">
							<button type="submit" class="btn btn-detail w-100 fw-bold">Lọc Kết Quả</button>
						</div>
					</form>
				</div>

				<div class="row g-4 mb-5">

					<%-- VÒNG LẶP ĐỔ DỮ LIỆU TỪ SQL SERVER RA ĐÂY --%>
						<c:forEach var="p" items="${dsPhong}">
							<div class="col-md-4">
								<div class="card room-card">
									<div class="card-img-wrapper">
										<img src="https://images.unsplash.com/photo-1522771731470-ea43222b49ae?ixlib=rb-4.0.3"
											class="card-img-top" alt="Room">
										<span class="price-tag">${p.giaThue} VNĐ</span>
									</div>
									<div class="card-body p-4">
										<h5 class="card-title">${p.tenPhong}</h5>
										<p class="card-text text-muted small">
											<i class="fa-solid fa-bed"></i> Loại phòng: ${p.loaiPhong} <br>
											<i class="fa-solid fa-info-circle"></i> Trạng thái: ${p.trangThai}
										</p>
										<a href="chi-tiet?id=${p.maPhong}"
											class="btn btn-detail w-100 py-2 fw-bold mt-3">Xem Chi Tiết</a>
									</div>
								</div>
							</div>
						</c:forEach>

						<%-- Nếu danh sách trống (không tìm thấy phòng) --%>
							<c:if test="${empty dsPhong}">
								<div class="col-12 text-center py-5">
									<h5 class="text-muted">Chưa có dữ liệu phòng nào trong hệ thống!</h5>
								</div>
							</c:if>

				</div>

				<nav aria-label="Page navigation" class="mb-5">
					<ul class="pagination justify-content-center">
						<li class="page-item disabled"><a class="page-link" href="#">Trang trước</a></li>
						<li class="page-item active"><a class="page-link" href="#">1</a></li>
						<li class="page-item"><a class="page-link" href="#">2</a></li>
						<li class="page-item"><a class="page-link" href="#">3</a></li>
						<li class="page-item"><a class="page-link" href="#">Trang sau</a></li>
					</ul>
				</nav>
			</div>

			<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
		</body>

		</html>