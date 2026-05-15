<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Trang Chủ | UIA Premium Dorms</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@400;600;700;800&display=swap" rel="stylesheet">

    <style>
        :root {
            --primary-navy: #0F172A;
            --accent-cyan: #2DD4BF;
            --bg-light: #F8FAFC;
        }

        html { scroll-behavior: smooth; }
        body { font-family: 'Montserrat', sans-serif; background-color: var(--bg-light); }

        /* --- NAVBAR --- */
        .navbar { background-color: white; box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05); padding: 15px 0; }
        .navbar-brand { font-weight: 800; font-size: 1.5rem; color: var(--primary-navy) !important; letter-spacing: -1px; }
        .navbar-brand span { color: var(--accent-cyan); }
        .nav-link { font-weight: 600; color: #64748B !important; margin: 0 10px; transition: 0.3s; }
        .nav-link:hover, .nav-link.active { color: var(--accent-cyan) !important; }

        .btn-login-nav {
            background-color: var(--primary-navy);
            color: white;
            border-radius: 8px;
            font-weight: 700;
            padding: 8px 20px;
            text-decoration: none;
            transition: 0.3s;
        }
        .btn-login-nav:hover { background-color: var(--accent-cyan); color: var(--primary-navy); }

        /* --- HERO SECTION --- */
        .hero {
            background: linear-gradient(rgba(15, 23, 42, 0.8), rgba(15, 23, 42, 0.9)),
                url('https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?ixlib=rb-4.0.3') center/cover;
            padding: 120px 0;
            color: white;
            text-align: center;
        }
        .hero h1 { font-weight: 800; font-size: 3rem; margin-bottom: 20px; }
        .hero p { font-size: 1.2rem; color: #CBD5E1; margin-bottom: 30px; }

        /* --- ROOM CARDS --- */
        .room-card { border: none; border-radius: 15px; overflow: hidden; box-shadow: 0 10px 30px rgba(0, 0, 0, 0.05); transition: 0.3s; position: relative; height: 100%; }
        .room-card:hover { transform: translateY(-10px); box-shadow: 0 15px 35px rgba(0, 0, 0, 0.1); }
        .card-img-wrapper { position: relative; }
        .card-img-top { height: 250px; object-fit: cover; }
        .price-tag { position: absolute; bottom: -15px; right: 20px; background-color: var(--accent-cyan); color: var(--primary-navy); font-weight: 800; padding: 8px 20px; border-radius: 20px; z-index: 2; }

        .card-title { font-weight: 800; color: var(--primary-navy); margin-bottom: 10px; }
        
        .btn-detail { background-color: var(--primary-navy); color: white; border-radius: 10px; transition: 0.3s; border: 2px solid var(--primary-navy); text-decoration: none; }
        .btn-detail:hover { background-color: white; color: var(--primary-navy); }
        
        .btn-booking { border: 2px solid var(--accent-cyan); color: var(--primary-navy); font-weight: 700; border-radius: 10px; transition: 0.3s; text-decoration: none; }
        .btn-booking:hover { background-color: var(--accent-cyan); color: white; }

        /* Cảnh báo phòng đã thuê */
        .room-card.rented .card-img-top { filter: grayscale(80%) opacity(0.7); }
        .room-card.rented .price-tag { background-color: #64748B; color: #E2E8F0; }
        
        .ribbon-wrapper { position: absolute; top: 15px; left: -10px; z-index: 10; }
        .ribbon-rented { background-color: #EF4444; color: white; font-weight: 800; font-size: 0.85rem; padding: 8px 20px; border-radius: 0 50px 50px 0; text-transform: uppercase; box-shadow: 0 4px 6px rgba(0, 0, 0, 0.2); }

        /* --- FEATURE SECTION --- */
        .feature-box { background: white; padding: 40px 20px; border-radius: 15px; text-align: center; box-shadow: 0 5px 20px rgba(0, 0, 0, 0.03); transition: 0.3s; height: 100%; }
        .feature-box:hover { transform: translateY(-5px); border-bottom: 4px solid var(--accent-cyan); }
        .feature-box i { font-size: 3rem; color: var(--primary-navy); margin-bottom: 20px; }
        .feature-box h5 { font-weight: 700; color: var(--primary-navy); }

        /* --- CONTACT SECTION --- */
        .contact-section { background-color: white; border-top: 1px solid #E2E8F0; }
        .contact-info i { color: var(--accent-cyan); font-size: 1.5rem; width: 40px; }
        .form-control { border-radius: 10px; padding: 12px; border: 1px solid #E2E8F0; background-color: var(--bg-light); }

        footer { background-color: var(--primary-navy); color: white; padding: 30px 0; text-align: center; }
    </style>
</head>

<body>

    <nav class="navbar navbar-expand-lg sticky-top">
        <div class="container">
            <a class="navbar-brand" href="trang-chu">UIA<span> DORMS</span></a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav mx-auto">
                    <li class="nav-item"><a class="nav-link active" href="trang-chu">Trang Chủ</a></li>
                    <li class="nav-item"><a class="nav-link" href="danh-sach">Danh Sách Phòng</a></li>
                    <li class="nav-item"><a class="nav-link" href="#tien-ich">Tiện Ích</a></li>
                    <li class="nav-item"><a class="nav-link" href="#lien-he">Liên Hệ</a></li>
                    
                    <%-- HIỂN THỊ LỊCH HẸN NẾU ĐÃ ĐĂNG NHẬP --%>
                    <c:if test="${not empty sessionScope.userLogined}">
                        <li class="nav-item">
                            <a class="nav-link fw-bold text-primary" href="lich-hen-cua-toi?sdt=${sessionScope.userLogined.sdt}">
                                <i class="fa-solid fa-calendar-check me-1"></i>Lịch Hẹn Của Tôi
                            </a>
                        </li>
                    </c:if>
                </ul>

                <%-- KIỂM TRA ĐĂNG NHẬP --%>
                <c:choose>
                    <c:when test="${not empty sessionScope.userLogined}">
                        <div class="d-flex align-items-center">
                            <span class="me-3 fw-bold" style="color: var(--primary-navy);">
                                👋 Chào, ${sessionScope.userLogined.hoTen}
                            </span>
                            <a href="logout" class="btn-login-nav" style="background-color: #EF4444;">
                                <i class="fa-solid fa-right-from-bracket me-2"></i>Đăng Xuất
                            </a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <a href="login" class="btn-login-nav"><i class="fa-solid fa-user me-2"></i>Đăng Nhập</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </nav>

    <div id="trang-chu" class="hero">
        <div class="container">
            <h1>Không Gian Sống Đẳng Cấp</h1>
            <p>Tìm kiếm căn hộ dịch vụ và phòng trọ cao cấp với tiện nghi vượt trội.</p>
            <form action="danh-sach" method="GET" class="bg-white p-3 rounded-4 mx-auto shadow" style="max-width: 600px;">
                <div class="input-group">
                    <input type="text" name="txtSearch" class="form-control border-0 shadow-none" placeholder="Bạn muốn tìm phòng nào?">
                    <button type="submit" class="btn btn-detail px-4">Tìm Kiếm</button>
                </div>
            </form>
        </div>
    </div>

    <%-- THÔNG BÁO ĐẶT LỊCH THÀNH CÔNG --%>
    <c:if test="${param.msg == 'success'}">
        <div class="container mt-4">
            <div class="alert alert-success alert-dismissible fade show shadow-sm" role="alert">
                <i class="fa-solid fa-circle-check me-2"></i><strong>Thành công!</strong> Yêu cầu đặt lịch của bạn đã được gửi.
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        </div>
    </c:if>

    <div id="danh-sach-phong" class="container my-5 py-5 position-relative">
        <div class="text-center mb-5">
            <h2 class="fw-bold" style="color: var(--primary-navy);">Phòng Nổi Bật</h2>
            <p class="text-muted">Khám phá các lựa chọn chỗ ở tốt nhất dành cho bạn</p>
        </div>

        <div class="row g-4">
            <%-- VÒNG LẶP ĐỔ DỮ LIỆU TỪ SQL SERVER --%>
            <c:forEach var="p" items="${dsPhongTrangChu}">
                <div class="col-md-4">
                    <div class="card room-card ${p.trangThai == 'Đã thuê' ? 'rented' : ''}">
                        <c:if test="${p.trangThai == 'Đã thuê'}">
                            <div class="ribbon-wrapper">
                                <div class="ribbon-rented"><i class="fa-solid fa-lock me-1"></i> Đã Thuê</div>
                            </div>
                        </c:if>
                        
                        <div class="card-img-wrapper">
                            <img src="https://images.unsplash.com/photo-1522771731470-ea43222b49ae?ixlib=rb-4.0.3" class="card-img-top" alt="Room">
                            <span class="price-tag">${p.giaThue} VNĐ</span>
                        </div>
                        
                        <div class="card-body p-4 text-center">
                            <h5 class="card-title">${p.tenPhong}</h5>
                            <p class="card-text text-muted small"><i class="fa-solid fa-bed"></i> Loại: ${p.loaiPhong}</p>
                            
                            <c:choose>
                                <c:when test="${p.trangThai == 'Đã thuê'}">
                                    <button class="btn btn-secondary w-100 py-2 fw-bold mt-3" disabled>Đã Hết Chỗ</button>
                                </c:when>
                                <c:otherwise>
                                    <div class="d-grid gap-2 mt-3">
                                        <a href="chi-tiet?id=${p.maPhong}" class="btn btn-detail py-2 fw-bold">Chi Tiết</a>
                                        <a href="dat-lich-hen?id=${p.maPhong}" class="btn btn-booking py-2 fw-bold">Đặt Lịch</a>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>

        <div class="text-center mt-5">
            <a href="danh-sach" class="btn btn-outline-dark px-4 py-2 rounded-pill fw-bold">Xem Tất Cả Phòng <i class="fa-solid fa-arrow-right ms-2"></i></a>
        </div>
    </div>

    <div id="tien-ich" class="container my-5 py-5 border-top">
        <div class="text-center mb-5">
            <h2 class="fw-bold" style="color: var(--primary-navy);">Tiện Ích Nội Khu</h2>
            <p class="text-muted">Đảm bảo trải nghiệm sống thoải mái và an toàn nhất</p>
        </div>

        <div class="row g-4">
            <div class="col-md-3">
                <div class="feature-box">
                    <i class="fa-solid fa-shield-halved"></i>
                    <h5>An Ninh 24/7</h5>
                    <p class="text-muted small mb-0">Camera giám sát các tầng, khóa vân tay thẻ từ ra vào cổng an toàn tuyệt đối.</p>
                </div>
            </div>
            <div class="col-md-3">
                <div class="feature-box">
                    <i class="fa-solid fa-wifi"></i>
                    <h5>Wifi Tốc Độ Cao</h5>
                    <p class="text-muted small mb-0">Hệ thống mạng cáp quang doanh nghiệp, bộ định tuyến riêng từng tầng.</p>
                </div>
            </div>
            <div class="col-md-3">
                <div class="feature-box">
                    <i class="fa-solid fa-motorcycle"></i>
                    <h5>Bãi Giữ Xe Rộng</h5>
                    <p class="text-muted small mb-0">Khu vực để xe thoáng mát ở tầng trệt, có bảo vệ và camera trông coi.</p>
                </div>
            </div>
            <div class="col-md-3">
                <div class="feature-box">
                    <i class="fa-solid fa-shirt"></i>
                    <h5>Khu Giặt Sấy</h5>
                    <p class="text-muted small mb-0">Trang bị sẵn máy giặt và máy sấy công suất lớn hoàn toàn miễn phí.</p>
                </div>
            </div>
        </div>
    </div>

    <div id="lien-he" class="contact-section py-5">
        <div class="container py-4">
            <div class="row g-5">
                <div class="col-md-5">
                    <h2 class="fw-bold mb-4" style="color: var(--primary-navy);">Liên Hệ Với Chúng Tôi</h2>
                    <p class="text-muted mb-4">Bạn cần tư vấn phòng hoặc báo cáo sự cố? Hãy để lại thông tin, quản lý tòa nhà sẽ gọi lại ngay.</p>

                    <div class="d-flex align-items-center mb-3 contact-info">
                        <i class="fa-solid fa-location-dot"></i>
                        <div>
                            <h6 class="mb-0 fw-bold">Địa chỉ</h6>
                            <span class="text-muted">Tòa nhà UIA, Số 123 Đường XYZ, TP. Đà Nẵng</span>
                        </div>
                    </div>
                    <div class="d-flex align-items-center mb-3 contact-info">
                        <i class="fa-solid fa-phone-volume"></i>
                        <div>
                            <h6 class="mb-0 fw-bold">Hotline</h6>
                            <span class="text-muted">0777434635 (Zalo/Call)</span>
                        </div>
                    </div>
                    <div class="d-flex align-items-center contact-info">
                        <i class="fa-solid fa-envelope"></i>
                        <div>
                            <h6 class="mb-0 fw-bold">Email</h6>
                            <span class="text-muted">tamnq.25ic@vku.udn.vn</span>
                        </div>
                    </div>
                </div>

                <div class="col-md-7">
                    <div class="bg-white p-4 rounded-4 shadow-sm border">
                        <form>
                            <div class="row g-3">
                                <div class="col-md-6">
                                    <input type="text" class="form-control" placeholder="Họ và tên của bạn">
                                </div>
                                <div class="col-md-6">
                                    <input type="tel" class="form-control" placeholder="Số điện thoại">
                                </div>
                                <div class="col-12">
                                    <textarea class="form-control" rows="4" placeholder="Bạn cần hỗ trợ điều gì?"></textarea>
                                </div>
                                <div class="col-12">
                                    <button type="submit" class="btn btn-detail w-100 py-3 fw-bold"><i class="fa-regular fa-paper-plane me-2"></i>GỬI TIN NHẮN</button>
                                </div>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <footer>
        <div class="container">
            <h5 class="fw-bold mb-3">UIA PREMIUM DORMS</h5>
            <p class="small text-muted mb-0">© 2026 Hệ thống quản lý phòng trọ cao cấp. All rights reserved.</p>
        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>