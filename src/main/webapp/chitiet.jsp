<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
		<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
			<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

				<!DOCTYPE html>
				<html lang="vi">

				<head>
					<meta charset="UTF-8">
					<title>${phong.tenPhong} | Premium Dorms</title>
					<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
						rel="stylesheet">
					<link rel="stylesheet"
						href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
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
							color: var(--primary-navy) !important;
							text-decoration: none;
						}

						.navbar-brand span {
							color: var(--accent-cyan);
						}

						.main-img {
							width: 100%;
							height: 450px;
							object-fit: cover;
							border-radius: 15px;
						}

						.room-title {
							font-weight: 800;
							color: var(--primary-navy);
							font-size: 2.2rem;
						}

						.badge-status {
							color: white;
							padding: 6px 16px;
							border-radius: 20px;
							font-weight: 600;
						}

						.bg-green {
							background-color: #10B981;
						}

						.bg-red {
							background-color: #EF4444;
						}

						.booking-card {
							background: white;
							border-radius: 15px;
							padding: 30px;
							box-shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
							border: 1px solid #e2e8f0;
							position: sticky;
							top: 100px;
						}

						.btn-book {
							background-color: var(--accent-cyan);
							color: var(--primary-navy);
							font-weight: 800;
							border-radius: 10px;
							border: none;
							transition: 0.3s;
						}

						.btn-book:hover {
							background-color: var(--primary-navy);
							color: white;
						}
					</style>
				</head>

				<body>

					<nav class="navbar navbar-expand-lg sticky-top mb-4">
						<div class="container">
							<a class="navbar-brand" href="trang-chu">PREMIUM<span>DORMS</span></a>
						</div>
					</nav>

					<div class="container my-5">
						<div class="row g-5">
							<div class="col-lg-8">
								<img src="https://images.unsplash.com/photo-1522771731470-ea43222b49ae?ixlib=rb-4.0.3"
									class="main-img mb-4">

								<div class="d-flex justify-content-between align-items-start mb-3">
									<div>
										<h1 class="room-title mb-1">${phong.tenPhong}</h1>
										<p class="text-muted"><i class="fa-solid fa-layer-group me-2"></i>Loại:
											<strong>${phong.loaiPhong}</strong></p>
									</div>

									<%-- CÁCH GIẢI QUYẾT TRIỆT ĐỂ: Chỉ cần chứa chữ "thuê" là khóa --%>
										<c:choose>
											<c:when test="${fn:containsIgnoreCase(phong.trangThai, 'thuê')}">
												<span class="badge-status bg-red"><i
														class="fa-solid fa-lock me-1"></i>Hết Phòng</span>
											</c:when>
											<c:otherwise>
												<span class="badge-status bg-green"><i
														class="fa-solid fa-check-circle me-1"></i>Sẵn Sàng</span>
											</c:otherwise>
										</c:choose>
								</div>

								<h4 class="fw-bold mb-3 border-bottom pb-2">Thông Tin Mô Tả</h4>
								<p class="text-secondary" style="line-height: 1.8;">
									Phòng sạch sẽ, thoáng mát, nằm trong khu vực an ninh. Giờ giấc tự do, có thang máy
									và camera giám sát 24/7.
								</p>
							</div>

							<div class="col-lg-4">
								<div class="booking-card">
									<p class="text-muted fw-bold mb-1">Giá thuê/Tháng</p>
									<h2 class="fw-bold mb-4" style="color: var(--primary-navy)">
										<fmt:formatNumber value="${phong.giaThue}" pattern="###,###" /> VNĐ
									</h2>

									<form action="dat-lich-hen" method="POST">
										<input type="hidden" name="idPhong" value="${phong.maPhong}">
										<div class="mb-3">
											<label class="form-label small fw-bold">Họ tên</label>
											<input type="text" name="tenKhach" class="form-control bg-light border-0"
												required>
										</div>
										<div class="mb-3">
											<label class="form-label small fw-bold">Số điện thoại</label>
											<input type="tel" name="sdtKhach" class="form-control bg-light border-0"
												required>
										</div>
										<div class="mb-4">
											<label class="form-label small fw-bold">Ngày xem phòng</label>
											<input type="date" name="ngayHen" class="form-control bg-light border-0"
												required>
										</div>

										<%-- CÁCH GIẢI QUYẾT TRIỆT ĐỂ: Chỉ cần chứa chữ "thuê" là khóa --%>
											<c:choose>
												<c:when test="${fn:containsIgnoreCase(phong.trangThai, 'thuê')}">
													<button type="button" class="btn btn-secondary w-100 py-3 mb-3"
														disabled>PHÒNG ĐÃ ĐƯỢC THUÊ</button>
												</c:when>
												<c:otherwise>
													<button type="submit" class="btn btn-book w-100 py-3 mb-3">LIÊN HỆ
														ĐẶT PHÒNG</button>
												</c:otherwise>
											</c:choose>
									</form>
								</div>
							</div>
						</div>
					</div>
				</body>

				</html>