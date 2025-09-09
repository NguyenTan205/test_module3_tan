<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Thêm mặt bằng mới</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-4">

<h2 class="mb-4">Thêm mặt bằng mới</h2>

<form action="matbang" method="post" class="row g-3 needs-validation" novalidate>
    <input type="hidden" name="action" value="insert"/>

    <div class="col-md-4">
        <label class="form-label">Mã mặt bằng</label>
        <input type="text" name="maMb" class="form-control" required
               pattern="^[A-Z0-9-]+$" placeholder="XXX-XX-XX (chữ hoa & số)">
    </div>

    <div class="col-md-4">
        <label class="form-label">Diện tích (m²)</label>
        <input type="number" name="dienTich" class="form-control" min="21" required>
    </div>

    <div class="col-md-4">
        <label class="form-label">Trạng thái</label>
        <select name="trangThai" class="form-select" required>
            <option value="">--Chọn--</option>
            <option value="Trống">Trống</option>
            <option value="Hạ tầng">Hạ tầng</option>
            <option value="Đầy đủ">Đầy đủ</option>
        </select>
    </div>

    <div class="col-md-4">
        <label class="form-label">Tầng</label>
        <select name="tang" class="form-select" required>
            <c:forEach begin="1" end="15" var="t">
                <option value="${t}">${t}</option>
            </c:forEach>
        </select>
    </div>

    <div class="col-md-4">
        <label class="form-label">Loại văn phòng</label>
        <select name="loaiVanPhong" class="form-select" required>
            <option value="">--Chọn--</option>
            <option value="Văn phòng chia sẻ">Văn phòng chia sẻ</option>
            <option value="Văn phòng trọn gói">Văn phòng trọn gói</option>
        </select>
    </div>

    <div class="col-md-4">
        <label class="form-label">Giá thuê (VNĐ)</label>
        <input type="number" name="giaThue" class="form-control" min="1000001" required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Ngày bắt đầu</label>
        <input type="text" name="ngayBatDau" class="form-control" placeholder="dd/MM/yyyy" required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Ngày kết thúc</label>
        <input type="text" name="ngayKetThuc" class="form-control" placeholder="dd/MM/yyyy" required>
    </div>

    <div class="col-12">
        <button type="submit" class="btn btn-success">Lưu</button>
        <a href="matbang?action=list" class="btn btn-secondary">Hủy</a>
    </div>
</form>

<script>
    // validation
    (function () {
        'use strict';
        const forms = document.querySelectorAll('.needs-validation');
        Array.from(forms).forEach(form => {
            form.addEventListener('submit', event => {
                if (!form.checkValidity()) {
                    event.preventDefault();
                    event.stopPropagation();
                }
                form.classList.add('was-validated');
            }, false);
        });
    })();
</script>

</body>
</html>
