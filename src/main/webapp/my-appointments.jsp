<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Lịch Hẹn Của Tôi | UIA Premium Dorms</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@400;600;700;800&display=swap" rel="stylesheet">
    <style>
        body { font-family: 'Montserrat', sans-serif; background-color: #F8FAFC; }
        .table-custom { background: white; border-radius: 15px; overflow: hidden; box-shadow: 0 5px 20px rgba(0,0,0,0.05); }
        .table-custom thead { background-color: #0F172A; color: white; }
        .badge { padding: 8px 12px; font-weight: 600; border-radius: 8px; }
    </style>
</head>
<body>

<div class="container mt-5 mb-5">
    <div class="d-flex align-items-center mb-4">
        <a href="trang-chu" class="btn btn-outline-dark me-3"><i class="fa-solid fa-arrow-left"></i> Về Trang Chủ</a>
        <h2 class="fw-bold mb-0" style="color: #0F172A;"><i class="fa-solid fa-calendar-list me-2"></i>Lịch Hẹn Của Tôi</h2>
    </div>

    <div class="table-custom">
        <table class="table table-hover align-middle mb-0">
            <thead class="table-dark">
                <tr>
                    <th class="py-3 px-4">Tên Phòng</th>
                    <th class="py-3">Ngày Hẹn</th>
                    <th class="py-3">Trạng Thái</th>
                    <th class="py-3 px-4">Ghi Chú Từ Chủ Nhà</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty dsLichHen}">
                        <tr>
                            <td colspan="4" class="text-center py-5 text-muted">
                                <i class="fa-regular fa-calendar-xmark fa-3x mb-3"></i>
                                <h5>Sếp chưa có lịch hẹn nào!</h5>
                            </td>
                        </tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="lh" items="${dsLichHen}">
                            <tr>
                                <td class="px-4 fw-bold text-primary">${lh.phong.tenPhong}</td>
                                <td><i class="fa-regular fa-clock me-1"></i> ${lh.ngayHen}</td>
                                <td>
                                    <%-- Nếu CSDL đẩy ra font lỗi, sếp sửa lại đoạn này khớp với CSDL nhé --%>
                                    <c:choose>
                                        <c:when test="${lh.trangThai == 'Chờ Duyệt' || lh.trangThai == 'Chờ duyệt'}">
                                            <span class="badge bg-warning text-dark"><i class="fa-solid fa-spinner fa-spin me-1"></i> Đang chờ xác nhận</span>
                                        </c:when>
                                        <c:when test="${lh.trangThai == 'Đã Duyệt' || lh.trangThai == 'Đã duyệt'}">
                                            <span class="badge bg-success"><i class="fa-solid fa-check-circle me-1"></i> Đã xác nhận - Mời bạn đến</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-secondary">${lh.trangThai}</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td class="px-4">
                                    <c:if test="${lh.trangThai == 'Đã Duyệt' || lh.trangThai == 'Đã duyệt'}">
                                        <small class="text-muted fw-bold text-success"><i class="fa-solid fa-bell me-1"></i>Vui lòng đến đúng giờ sếp nhé!</small>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>