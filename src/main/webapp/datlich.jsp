<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
		<!DOCTYPE html>
		<html lang="vi">

		<head>
			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">
			<title>Đặt Lịch Xem Phòng | UIA Premium Dorms</title>

			<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
			<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
			<link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@400;600;700;800&display=swap"
				rel="stylesheet">

			<style>
				body {
					font-family: 'Montserrat', sans-serif;
					background: linear-gradient(rgba(15, 23, 42, 0.85), rgba(15, 23, 42, 0.95)),
						url('https://images.unsplash.com/photo-1554995207-c18c203602cb?ixlib=rb-4.0.3') center/cover fixed;
					min-height: 100vh;
					display: flex;
					align-items: center;
					justify-content: center;
					padding: 20px;
				}

				.booking-card {
					background: rgba(255, 255, 255, 0.98);
					border-radius: 24px;
					box-shadow: 0 20px 50px rgba(0, 0, 0, 0.3);
					width: 100%;
					max-width: 550px;
					overflow: hidden;
					animation: fadeInUp 0.6s ease-out;
				}

				@keyframes fadeInUp {
					from {
						opacity: 0;
						transform: translateY(30px);
					}

					to {
						opacity: 1;
						transform: translateY(0);
					}
				}

				.card-header-custom {
					background: #0F172A;
					color: white;
					padding: 30px;
					text-align: center;
				}

				.brand-text {
					font-weight: 800;
					font-size: 1.5rem;
					letter-spacing: -1px;
					margin-bottom: 5px;
				}

				.brand-text span {
					color: #2DD4BF;
				}

				.form-container {
					padding: 40px;
				}

				.room-info-badge {
					background: rgba(45, 212, 191, 0.1);
					color: #0D9488;
					padding: 10px 15px;
					border-radius: 12px;
					font-weight: 700;
					display: inline-block;
					margin-bottom: 25px;
					border: 1px dashed #2DD4BF;
				}

				.form-label {
					font-weight: 600;
					color: #475569;
					font-size: 0.9rem;
					margin-bottom: 8px;
				}

				.form-control {
					border-radius: 12px;
					padding: 12px 15px;
					border: 1px solid #E2E8F0;
					transition: all 0.3s;
				}

				.form-control:focus {
					box-shadow: 0 0 0 4px rgba(45, 212, 191, 0.15);
					border-color: #2DD4BF;
				}

				.btn-submit {
					background: #0F172A;
					color: white;
					border: none;
					padding: 15px;
					border-radius: 12px;
					font-weight: 700;
					width: 100%;
					margin-top: 20px;
					transition: 0.3s;
					text-transform: uppercase;
					letter-spacing: 1px;
				}

				.btn-submit:hover {
					background: #2DD4BF;
					color: #0F172A;
					transform: translateY(-3px);
					box-shadow: 0 10px 20px rgba(45, 212, 191, 0.3);
				}

				.back-link {
					display: block;
					text-align: center;
					margin-top: 20px;
					color: #64748B;
					text-decoration: none;
					font-size: 0.9rem;
					transition: 0.3s;
				}

				.back-link:hover {
					color: #0F172A;
				}
			</style>
		</head>

		<body>

			<div class="booking-card">
				<div class="card-header-custom">
					<div class="brand-text">UIA<span> DORMS</span></div>
					<h4 class="mb-0 fw-bold">Đặt Lịch Xem Phòng</h4>
				</div>

				<div class="form-container">
					<div class="text-center">
						<div class="room-info-badge">
							<i class="fa-solid fa-door-open me-2"></i>
							Đang đặt: ${phongHen.tenPhong != null ? phongHen.tenPhong : 'Phòng đang chọn'}
						</div>
					</div>

					<form action="dat-lich-hen" method="POST">
						<%-- Lấy ID "bao nổ" : Thử lấy từ object, nếu rỗng thì lấy từ URL --%>
							<c:set var="finalId" value="${phongHen.maPhong != null ? phongHen.maPhong : param.id}" />
							<input type="hidden" name="maPhong" value="${finalId}">

							<div class="row">
								<div class="col-md-12 mb-3">
									<label class="form-label">Họ và Tên khách hàng</label>
									<div class="input-group">
										<span class="input-group-text bg-light border-end-0"><i
												class="fa-solid fa-user text-muted"></i></span>
										<input type="text" class="form-control border-start-0" name="tenKhach"
											placeholder="Nhập họ tên của bạn" required>
									</div>
								</div>

								<div class="col-md-6 mb-3">
									<label class="form-label">Số điện thoại</label>
									<div class="input-group">
										<span class="input-group-text bg-light border-end-0"><i
												class="fa-solid fa-phone text-muted"></i></span>
										<input type="tel" class="form-control border-start-0" name="sdt"
											placeholder="0xxx xxx xxx" required>
									</div>
								</div>

								<div class="col-md-6 mb-3">
									<label class="form-label">Ngày muốn xem</label>
									<div class="input-group">
										<span class="input-group-text bg-light border-end-0"><i
												class="fa-solid fa-calendar-days text-muted"></i></span>
										<input type="date" class="form-control border-start-0" name="ngayHen"
											id="ngayHen" required>
									</div>
								</div>

								<div class="col-md-12 mb-3">
									<label class="form-label">Ghi chú thêm (nếu có)</label>
									<textarea class="form-control" name="ghiChu" rows="3"
										placeholder="Bạn muốn nhắn nhủ gì tới chủ nhà không?"></textarea>
								</div>
							</div>

							<button type="submit" class="btn btn-submit">
								Xác nhận đặt lịch <i class="fa-solid fa-paper-plane ms-2"></i>
							</button>
					</form>
					<a href="trang-chu" class="back-link">
						<i class="fa-solid fa-chevron-left me-1"></i> Quay lại trang chủ
					</a>
				</div>
			</div>

			<script>
				// Không cho chọn ngày trong quá khứ
				const today = new Date().toISOString().split('T')[0];
				document.getElementById('ngayHen').setAttribute('min', today);
			</script>

			<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
		</body>

		</html>