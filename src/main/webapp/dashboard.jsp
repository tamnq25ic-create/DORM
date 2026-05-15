<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
		<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
			<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

				<!DOCTYPE html>
				<html lang="vi">

				<head>
					<meta charset="UTF-8">
					<meta name="viewport" content="width=device-width, initial-scale=1.0">
					<title>Admin Dashboard | Premium Dorms</title>

					<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
						rel="stylesheet">
					<link rel="stylesheet"
						href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
					<link
						href="https://fonts.googleapis.com/css2?family=Montserrat:wght@400;500;600;700;800&display=swap"
						rel="stylesheet">

					<style>
						:root {
							--primary-navy: #0F172A;
							--accent-cyan: #2DD4BF;
							--bg-light: #F1F5F9;
							--sidebar-width: 260px;
						}

						body {
							font-family: 'Montserrat', sans-serif;
							background-color: var(--bg-light);
							overflow-x: hidden;
						}

						/* --- SIDEBAR --- */
						.sidebar {
							width: var(--sidebar-width);
							height: 100vh;
							background-color: var(--primary-navy);
							position: fixed;
							top: 0;
							left: 0;
							padding-top: 20px;
							z-index: 1000;
						}

						.sidebar-brand {
							font-weight: 800;
							font-size: 1.5rem;
							text-align: center;
							margin-bottom: 40px;
							display: block;
							text-decoration: none;
							color: white;
						}

						.sidebar-brand span {
							color: var(--accent-cyan);
						}

						.nav-menu {
							list-style: none;
							padding: 0;
						}

						.nav-menu li {
							margin-bottom: 5px;
						}

						.nav-menu a {
							display: flex;
							align-items: center;
							padding: 15px 25px;
							color: #CBD5E1;
							text-decoration: none;
							font-weight: 600;
							transition: 0.3s;
							cursor: pointer;
						}

						.nav-menu a i {
							width: 30px;
							font-size: 1.1rem;
						}

						.nav-menu a:hover,
						.nav-menu a.active {
							background-color: rgba(45, 212, 191, 0.1);
							color: var(--accent-cyan);
							border-right: 4px solid var(--accent-cyan);
						}

						/* --- MAIN CONTENT --- */
						.main-content {
							margin-left: var(--sidebar-width);
							padding: 30px;
						}

						.admin-header {
							display: flex;
							justify-content: space-between;
							align-items: center;
							margin-bottom: 30px;
							background: white;
							padding: 15px 30px;
							border-radius: 15px;
							box-shadow: 0 4px 15px rgba(0, 0, 0, 0.03);
						}

						.admin-profile {
							display: flex;
							align-items: center;
							gap: 15px;
						}

						.admin-profile img {
							width: 45px;
							height: 45px;
							border-radius: 50%;
							object-fit: cover;
						}

						/* --- SECTION NỘI DUNG --- */
						.content-section {
							display: none;
							animation: fadeIn 0.4s ease-in-out;
						}

						.content-section.active {
							display: block;
						}

						@keyframes fadeIn {
							from {
								opacity: 0;
								transform: translateY(10px);
							}

							to {
								opacity: 1;
								transform: translateY(0);
							}
						}

						/* UI Elements */
						.stat-card {
							background: white;
							padding: 25px;
							border-radius: 15px;
							box-shadow: 0 4px 15px rgba(0, 0, 0, 0.03);
							display: flex;
							align-items: center;
							justify-content: space-between;
							border-left: 5px solid var(--accent-cyan);
						}

						.stat-info h3 {
							font-size: 1.6rem;
							font-weight: 800;
							color: var(--primary-navy);
							margin: 0;
						}

						.stat-info p {
							color: #64748B;
							margin: 0;
							font-weight: 500;
							font-size: 0.85rem;
						}

						.stat-icon {
							width: 50px;
							height: 50px;
							border-radius: 12px;
							display: flex;
							align-items: center;
							justify-content: center;
							font-size: 1.5rem;
							background: rgba(45, 212, 191, 0.1);
							color: var(--accent-cyan);
						}

						.table-wrapper {
							background: white;
							border-radius: 15px;
							padding: 25px;
							box-shadow: 0 4px 15px rgba(0, 0, 0, 0.03);
							margin-top: 30px;
						}

						.table th {
							color: #64748B;
							font-weight: 600;
							border-top: none;
						}

						.table td {
							vertical-align: middle;
							font-weight: 500;
							color: var(--primary-navy);
						}

						.badge-status {
							padding: 6px 12px;
							border-radius: 20px;
							font-weight: 600;
							font-size: 0.8rem;
							display: inline-block;
						}

						.bg-green {
							background: rgba(16, 185, 129, 0.1);
							color: #10B981;
						}

						.bg-orange {
							background: rgba(245, 158, 11, 0.1);
							color: #F59E0B;
						}

						.bg-red {
							background: rgba(239, 68, 68, 0.1);
							color: #EF4444;
						}

						.btn-action {
							width: 32px;
							height: 32px;
							border-radius: 8px;
							border: none;
							display: inline-flex;
							align-items: center;
							justify-content: center;
							transition: 0.3s;
							margin-right: 5px;
							text-decoration: none;
						}

						.btn-edit {
							background: rgba(59, 130, 246, 0.1);
							color: #3B82F6;
						}

						.btn-edit:hover {
							background: #3B82F6;
							color: white;
						}

						.btn-delete {
							background: rgba(239, 68, 68, 0.1);
							color: #EF4444;
						}

						.btn-delete:hover {
							background: #EF4444;
							color: white;
						}
					</style>
				</head>

				<body>

					<div class="sidebar">
						<a href="#" class="sidebar-brand">PREMIUM<span>ADMIN</span></a>
						<ul class="nav-menu">
							<li><a class="nav-link active" data-target="tong-quan"><i class="fa-solid fa-chart-pie"></i>
									Tổng Quan</a></li>
							<li><a class="nav-link" data-target="quan-ly-phong"><i class="fa-solid fa-door-open"></i>
									Quản Lý Phòng</a></li>
							<li><a class="nav-link" data-target="khach-thue"><i class="fa-solid fa-users"></i> Khách
									Thuê</a></li>
								<li><a class="nav-link" data-target="quan-ly-hop-dong"><i
											class="fa-solid fa-file-contract"></i> Hợp Đồng</a></li>
								<li><a class="nav-link" data-target="lich-hen"><i
											class="fa-regular fa-calendar-check"></i> Lịch Hẹn Xem</a></li>
								<li><a class="nav-link" data-target="hoa-don"><i
											class="fa-solid fa-file-invoice-dollar"></i> Hóa Đơn</a></li>
								<li><a class="nav-link" data-target="cai-dat"><i class="fa-solid fa-gear"></i> Cài
										Đặt</a></li>
								<li style="margin-top: 50px;"><a href="${pageContext.request.contextPath}/logout"
										style="color: #EF4444;"><i class="fa-solid fa-arrow-right-from-bracket"></i>
										Đăng Xuất</a></li>
						</ul>
					</div>

					<div class="main-content">
						<div class="admin-header">
							<div>
								<h4 class="fw-bold mb-0" id="header-title" style="color: var(--primary-navy);">Tổng Quan
									Hệ Thống</h4>
							</div>
							<div class="admin-profile">
								<div class="text-end d-none d-md-block">
									<div class="fw-bold" style="color: var(--primary-navy);">
										${sessionScope.userLogined.hoTen}</div>
								</div>
								<img src="https://ui-avatars.com/api/?name=${sessionScope.userLogined.hoTen}&background=0F172A&color=2DD4BF"
									alt="Admin">
							</div>
						</div>

						<div id="tong-quan" class="content-section active">
							<div class="row g-4">
								<div class="col-md-3">
									<div class="stat-card">
										<div class="stat-info">
											<p>Tổng Phòng</p>
											<h3>${tongPhong}</h3>
										</div>
										<div class="stat-icon"><i class="fa-solid fa-building"></i></div>
									</div>
								</div>
								<div class="col-md-3">
									<div class="stat-card">
										<div class="stat-info">
											<p>Đang Trống</p>
											<h3>${phongTrong}</h3>
										</div>
										<div class="stat-icon"><i class="fa-solid fa-door-open"></i></div>
									</div>
								</div>
								<div class="col-md-3">
									<div class="stat-card">
										<div class="stat-info">
											<p>Lịch Hẹn Mới</p>
											<h3>${lichHenMoi}</h3>
										</div>
										<div class="stat-icon"><i class="fa-solid fa-bell"></i></div>
									</div>
								</div>
								<div class="col-md-3">
									<div class="stat-card">
										<div class="stat-info">
											<p>Doanh Thu</p>
											<h3>
												<fmt:formatNumber value="${doanhThu}" pattern="###,###" /> đ
											</h3>
										</div>
										<div class="stat-icon"><i class="fa-solid fa-wallet"></i></div>
									</div>
								</div>
							</div>
							<div class="table-wrapper text-center mt-5 py-5">
								<img src="https://cdn-icons-png.flaticon.com/512/3256/3256114.png" width="120"
									class="mb-3 opacity-50">
								<h5 class="text-muted">Dữ liệu thống kê tháng
									<fmt:formatDate value="<%= new java.util.Date() %>" pattern="MM/yyyy" />
								</h5>
							</div>
						</div>

						<div id="quan-ly-phong" class="content-section">
							<div class="d-flex justify-content-between mb-3">
								<input type="text" class="form-control w-25" placeholder="Tìm kiếm phòng...">
								<button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#modalThemPhong"
									style="background: var(--accent-cyan); border: none; color: var(--primary-navy); font-weight: bold;">
									<i class="fa-solid fa-plus me-2"></i>Thêm Phòng Mới
								</button>
							</div>
							<div class="table-wrapper mt-0">
								<table class="table table-hover">
									<thead>
										<tr>
											<th>Phòng</th>
											<th>Loại Phòng</th>
											<th>Giá Thuê</th>
											<th>Trạng Thái</th>
											<th>Hành Động</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="p" items="${dsPhong}">
											<tr>
												<td><strong>${p.tenPhong}</strong></td>
												<td>${p.loaiPhong}</td>
												<td>
													<fmt:formatNumber value="${p.giaThue}" pattern="###,###" /> đ
												</td>
												<td>
													<c:choose>
														<c:when test="${fn:containsIgnoreCase(p.trangThai, 'Trống')}">
															<span class="badge-status bg-green">Sẵn Sàng</span>
														</c:when>
														<c:otherwise>
															<span class="badge-status bg-red">${p.trangThai}</span>
														</c:otherwise>
													</c:choose>
												</td>
												<td>
													<button class="btn-action btn-edit"><i
															class="fa-solid fa-pen"></i></button>
													<a href="${pageContext.request.contextPath}/doi-trang-thai?id=${p.maPhong}"
														class="btn-action"
														style="background: rgba(245, 158, 11, 0.1); color: #F59E0B;"
														title="Đổi trạng thái"><i class="fa-solid fa-rotate"></i></a>
													<a href="${pageContext.request.contextPath}/xoa-phong?id=${p.maPhong}"
														class="btn-action btn-delete"
														onclick="return confirm('Xóa phòng này?');"><i
															class="fa-solid fa-trash"></i></a>
												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</div>

						<div id="khach-thue" class="content-section">
							<div class="table-wrapper mt-0">
								<table class="table table-hover">
									<thead>
										<tr>
											<th>Tên Khách</th>
											<th>Số Điện Thoại</th>
											<th>Phòng</th>
											<th>Ngày Vào</th>
											<th>CCCD</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="k" items="${dsKhach}">
											<tr>
												<td>${k.tenKhach}</td>
												<td>${k.sdt}</td>
												<td><strong>${k.phong.tenPhong}</strong></td>
												<td>${k.ngayChuyenVao}</td>
												<td>${k.cccd}</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</div>

						<div id="quan-ly-hop-dong" class="content-section">
							<div class="d-flex justify-content-between mb-3">
								<input type="text" class="form-control w-25" placeholder="Tìm số hợp đồng...">
								<button class="btn btn-primary" data-bs-toggle="modal"
									data-bs-target="#modalThemHopDong"
									style="background: var(--accent-cyan); border: none; color: var(--primary-navy); font-weight: bold;">
									<i class="fa-solid fa-file-signature me-2"></i>Tạo Hợp Đồng Mới
								</button>
							</div>
							<div class="table-wrapper mt-0">
								<table class="table table-hover">
									<thead>
										<tr>
											<th>Mã HĐ</th>
											<th>Khách Thuê</th>
											<th>Phòng</th>
											<th>Ngày Ký</th>
											<th>Ngày Vào Ở</th> <th>Hết Hạn</th>
											<th>Tiền Cọc</th>
											<th>Trạng Thái</th>
											<th>Hành Động</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="hd" items="${dsHopDong}">
											<tr>
												<td>#HD-${hd.maHopDong}</td>
												<td>${hd.khachThue.tenKhach}</td>
												<td><strong>${hd.phong.tenPhong}</strong></td>
												<td>
													<fmt:formatDate value="${hd.ngayKy}" pattern="dd/MM/yyyy" />
												</td>
												<td>
													<fmt:formatDate value="${hd.ngayVaoO}" pattern="dd/MM/yyyy" /> </td>
												<td>
													<fmt:formatDate value="${hd.ngayHetHan}" pattern="dd/MM/yyyy" />
												</td>
												<td>
													<fmt:formatNumber value="${hd.tienCoc}" pattern="###,###" /> đ
												</td>
												<td>
													<span
														class="badge-status ${fn:containsIgnoreCase(hd.trangThai, 'Hiệu Lực') ? 'bg-green' : 'bg-red'}">
														${hd.trangThai}
													</span>
												</td>
												<td>
													<button class="btn-action btn-edit" title="Chi tiết"><i
															class="fa-solid fa-eye"></i></button>
													<a href="${pageContext.request.contextPath}/xoa-hop-dong?id=${hd.maHopDong}"
														class="btn-action btn-delete" title="Thanh lý"
														onclick="return confirm('Thanh lý hợp đồng này?');"><i
															class="fa-solid fa-file-circle-xmark"></i></a>
												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</div>

						<div id="lich-hen" class="content-section">
							<div class="table-wrapper mt-0">
								<table class="table table-hover">
									<thead>
										<tr>
											<th>Khách Hàng</th>
											<th>SĐT</th>
											<th>Phòng</th>
											<th>Ngày Hẹn</th>
											<th>Trạng Thái</th>
											<th>Duyệt</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="lh" items="${dsLichHen}">
											<tr>
												<td>${lh.tenKhach}</td>
												<td>${lh.sdt}</td>
												<td>${lh.phong.tenPhong}</td>
												<td>${lh.ngayHen}</td>
												<td><span
														class="badge-status ${fn:containsIgnoreCase(lh.trangThai, 'Chờ') ? 'bg-orange' : 'bg-green'}">${lh.trangThai}</span>
												</td>
												<td>
													<c:if test="${fn:containsIgnoreCase(lh.trangThai, 'Chờ')}">
														<a href="${pageContext.request.contextPath}/duyet-hen?id=${lh.maHen}"
															class="btn-action btn-edit"><i
																class="fa-solid fa-check"></i></a>
													</c:if>
												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</div>

						<div id="hoa-don" class="content-section">
							<div class="table-wrapper mt-0">
								<table class="table table-hover">
									<thead>
										<tr>
											<th>Mã HD</th>
											<th>Phòng</th>
											<th>Kỳ Thanh Toán</th>
											<th>Tổng Tiền</th>
											<th>Trạng Thái</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="hd" items="${dsHoaDon}">
											<tr>
												<td>#HD00${hd.maHD}</td>
												<td>${hd.phong.tenPhong}</td>
												<td>${hd.kyThanhToan}</td>
												<td>
													<fmt:formatNumber value="${hd.tongTien}" pattern="###,###" /> đ
												</td>
												<td><span
														class="badge-status ${fn:containsIgnoreCase(hd.trangThai, 'Thu Tiền') ? 'bg-green' : 'bg-red'}">${hd.trangThai}</span>
												</td>
											</tr>
										</c:forEach>
									</tbody>
								</table>
							</div>
						</div>

						<div id="cai-dat" class="content-section">
							    <div class="table-wrapper mt-0" style="max-width: 600px;">
							        <h5 class="fw-bold mb-4">Thông Tin Quản Trị Viên</h5>
							        
							        <%
							            String msg = request.getParameter("msg");
							            if("mat_khau_khong_khop".equals(msg)) { 
							                out.print("<div class='alert alert-warning'>Xác nhận mật khẩu mới không khớp!</div>"); 
							            } else if("sai_mat_khau_cu".equals(msg)) { 
							                out.print("<div class='alert alert-danger'>Mật khẩu hiện tại không đúng!</div>"); 
							            } else if("loi_he_thong".equals(msg)) { 
							                out.print("<div class='alert alert-danger'>Đã xảy ra lỗi hệ thống!</div>"); 
							            }
							        %>
							
							        <form action="${pageContext.request.contextPath}/doi-mat-khau" method="POST">
							            <div class="mb-3">
							                <label class="form-label text-muted">Tên hiển thị</label>
							                <input type="text" class="form-control" value="${sessionScope.userLogined.hoTen}" disabled style="background-color: #f8f9fa;">
							            </div>
							            <div class="mb-3">
							                <label class="form-label text-muted">Số điện thoại (Tài khoản)</label>
							                <input type="text" class="form-control" value="${sessionScope.userLogined.sdt}" disabled style="background-color: #f8f9fa;">
							            </div>
							            
							            <hr class="my-4">
							            <h6 class="fw-bold mb-3" style="color: var(--accent-cyan);">Đổi Mật Khẩu</h6>
							
							            <div class="mb-3">
							                <label class="form-label text-muted">Mật khẩu hiện tại (*)</label>
							                <input type="password" name="matKhauCu" class="form-control" required placeholder="Nhập mật khẩu đang dùng...">
							            </div>
							            <div class="mb-3">
							                <label class="form-label text-muted">Mật khẩu mới (*)</label>
							                <input type="password" name="matKhauMoi" class="form-control" required placeholder="Nhập mật khẩu mới...">
							            </div>
							            <div class="mb-4">
							                <label class="form-label text-muted">Xác nhận mật khẩu mới (*)</label>
							                <input type="password" name="xacNhanMatKhau" class="form-control" required placeholder="Nhập lại mật khẩu mới...">
							            </div>
							            
							            <button type="submit" class="btn btn-primary w-100 fw-bold"
							                style="background: var(--primary-navy); border: none;">CẬP NHẬT MẬT KHẨU</button>
							        </form>
							    </div>
							</div>
					</div>

					<div class="modal fade" id="modalThemPhong" tabindex="-1" aria-hidden="true">
						<div class="modal-dialog">
							<div class="modal-content">
								<div class="modal-header">
									<h5 class="modal-title fw-bold" style="color: var(--primary-navy);">Thêm Phòng Mới
									</h5>
									<button type="button" class="btn-close" data-bs-dismiss="modal"
										aria-label="Close"></button>
								</div>
								<form action="${pageContext.request.contextPath}/them-phong" method="POST">
									<div class="modal-body">
										<div class="mb-3"><label class="form-label text-muted">Tên Phòng</label><input
												type="text" name="tenPhong" class="form-control" required
												placeholder="P.101"></div>
										<div class="mb-3">
											<label class="form-label text-muted">Loại Phòng</label>
											<select name="loaiPhong" class="form-select">
												<option value="Phòng Đơn">Phòng Đơn</option>
												<option value="Phòng Đôi">Phòng Đôi</option>
												<option value="Phòng VIP">Phòng VIP</option>
											</select>
										</div>
										<div class="mb-3"><label class="form-label text-muted">Giá Thuê</label><input
												type="number" name="giaThue" class="form-control" required></div>
										<div class="mb-3">
											<label class="form-label text-muted">Trạng Thái</label>
											<select name="trangThai" class="form-select">
												<option value="Đang Trống">Đang Trống</option>
												<option value="Đang Thuê">Đang Thuê</option>
											</select>
										</div>
									</div>
									<div class="modal-footer">
										<button type="button" class="btn btn-secondary"
											data-bs-dismiss="modal">Hủy</button>
										<button type="submit" class="btn btn-primary"
											style="background: var(--primary-navy); border: none;">Lưu Phòng</button>
									</div>
								</form>
							</div>
						</div>
					</div>

					<div class="modal fade" id="modalThemHopDong" tabindex="-1" aria-hidden="true">
						<div class="modal-dialog">
							<div class="modal-content">
								<div class="modal-header">
									<h5 class="modal-title fw-bold" style="color: var(--primary-navy);">Tạo Hợp Đồng Mới
									</h5>
									<button type="button" class="btn-close" data-bs-dismiss="modal"
										aria-label="Close"></button>
								</div>
								<form action="${pageContext.request.contextPath}/them-hop-dong" method="POST">
									<div class="modal-body">
										<div class="mb-3">
											<label class="form-label text-muted">Khách Thuê</label>
											<select name="maKhach" class="form-select">
												<c:forEach var="k" items="${dsKhach}">
													<option value="${k.maKhach}">${k.tenKhach}</option>
												</c:forEach>
											</select>
										</div>
										<div class="mb-3">
											<label class="form-label text-muted">Phòng</label>
											<select name="maPhong" class="form-select">
												<c:forEach var="p" items="${dsPhong}">
													<c:if test="${fn:containsIgnoreCase(p.trangThai, 'Trống')}">
														<option value="${p.maPhong}">${p.tenPhong}</option>
													</c:if>
												</c:forEach>
											</select>
										</div>
										<div class="row">
											<div class="col-4 mb-3">
												<label class="form-label text-muted">Ngày Ký</label>
												<input type="date" name="ngayKy" class="form-control" required>
											</div>
											<div class="col-4 mb-3">
												<label class="form-label text-muted">Ngày Vào Ở</label>
												<input type="date" name="ngayVaoO" class="form-control" required>
											</div>
											<div class="col-4 mb-3">
												<label class="form-label text-muted">Ngày Hết Hạn</label>
												<input type="date" name="ngayHetHan" class="form-control" required>
											</div>
										</div>
										<div class="mb-3">
											<label class="form-label text-muted">Tiền Cọc (VNĐ)</label>
											<input type="number" name="tienCoc" class="form-control" required>
										</div>
									</div>
									<div class="modal-footer">
										<button type="button" class="btn btn-secondary"
											data-bs-dismiss="modal">Hủy</button>
										<button type="submit" class="btn btn-primary"
											style="background: var(--primary-navy); border: none;">Xác Nhận Ký</button>
									</div>
								</form>
							</div>
						</div>
					</div>

					<script>
						const navLinks = document.querySelectorAll('.nav-link');
						const sections = document.querySelectorAll('.content-section');
						const headerTitle = document.getElementById('header-title');

						function activateTab(targetId) {
							navLinks.forEach(l => l.classList.remove('active'));
							sections.forEach(sec => sec.classList.remove('active'));

							const activeLink = document.querySelector(`.nav-link[data-target="${targetId}"]`);
							if (activeLink) {
								activeLink.classList.add('active');
								headerTitle.textContent = activeLink.textContent.trim();
							}

							const activeSection = document.getElementById(targetId);
							if (activeSection) activeSection.classList.add('active');

							localStorage.setItem('currentAdminTab', targetId);
						}

						navLinks.forEach(link => {
							link.addEventListener('click', function (e) {
								e.preventDefault();
								activateTab(this.getAttribute('data-target'));
							});
						});

						document.addEventListener("DOMContentLoaded", () => {
							const savedTab = localStorage.getItem('currentAdminTab');
							activateTab(savedTab || 'tong-quan');
						});
					</script>

					<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
				</body>

				</html>