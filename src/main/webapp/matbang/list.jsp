<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Danh sách mặt bằng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-4">

<h2 class="mb-4">Danh sách mặt bằng</h2>

<%--Thanh tìm kiếm--%>
<form action="matbang" method="get" class="row g-3 mb-4">
    <input type="hidden" name="action" value="search"/>

    <div class="col-md-4">
        <label class="form-label">Loại mặt bằng</label>
        <select class="form-select" name="loai">
            <option value="">Tất cả</option>
            <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
            <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
        </select>
    </div>

    <div class="col-md-3">
        <label class="form-label">Giá tối đa</label>
        <input type="number" name="gia" class="form-control" placeholder=">= 1.000.000">
    </div>

    <div class="col-md-2">
        <label class="form-label">Tầng</label>
        <select class="form-select" name="tang">
            <option value="">Tất cả</option>
            <c:forEach begin="1" end="15" var="t">
                <option value="${t}">${t}</option>
            </c:forEach>
        </select>
    </div>

    <div class="col-md-3 align-self-end">
        <button class="btn btn-primary">Tìm kiếm</button>
        <a href="matbang?action=list" class="btn btn-secondary">Reset</a>
        <a href="../create.jsp" class="btn btn-success">+ Thêm mới</a>
    </div>
</form>

<%--Bảng danh sách--%>
<table class="table table-striped table-bordered">
    <thead class="table-dark">
    <tr>
        <th>Mã MB</th>
        <th>Diện tích (m²)</th>
        <th>Trạng thái</th>
        <th>Tầng</th>
        <th>Loại văn phòng</th>
        <th>Giá thuê (VNĐ)</th>
        <th>Ngày bắt đầu</th>
        <th>Ngày kết thúc</th>
        <th>Hành động</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="mb" items="${listMatBang}">
        <tr>
            <td>${mb.maMb}</td>
            <td>${mb.dienTich}</td>
            <td>${mb.trangThai}</td>
            <td>${mb.tang}</td>
            <td>${mb.loaiVanPhong}</td>
            <td>${mb.giaThue}</td>
            <td>${mb.ngayBatDau}</td>
            <td>${mb.ngayKetThuc}</td>
            <td>
                <a href="matbang?action=delete&maMb=${mb.maMb}"
                   class="btn btn-danger btn-sm"
                   onclick="return confirm('Bạn có chắc muốn xóa với mặt bằng này không?');">Xóa</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>
