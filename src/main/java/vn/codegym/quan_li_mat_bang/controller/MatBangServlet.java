package vn.codegym.quan_li_mat_bang.controller;

import vn.codegym.quan_li_mat_bang.model.MatBang;
import vn.codegym.quan_li_mat_bang.service.IMatBangDAO;
import vn.codegym.quan_li_mat_bang.service.MatBangDAO;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@WebServlet(name = "MatBangServlet", urlPatterns = "/matbang")
public class MatBangServlet extends HttpServlet {
    private IMatBangDAO matBangDAO;

    @Override
    public void init() {
        matBangDAO = new MatBangDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "";
        switch (action) {
            case "insert":
                insertMatBang(request, response);
                break;
            default:
                listMatBang(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "";
        switch (action) {
            case "create":
                showCreateForm(request, response);
                break;
            case "delete":
                deleteMatBang(request, response);
                break;
            case "search":
                searchMatBang(request, response);
                break;
            default:
                listMatBang(request, response);
        }
    }

    private void listMatBang(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<MatBang> list = matBangDAO.selectAll();
        request.setAttribute("listMatBang", list);
        RequestDispatcher dispatcher = request.getRequestDispatcher("matbang/list.jsp");
        dispatcher.forward(request, response);
    }

    private void showCreateForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("matbang/create.jsp");
        dispatcher.forward(request, response);
    }

    private void insertMatBang(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String maMb = request.getParameter("maMb");
        String dienTichStr = request.getParameter("dienTich");
        String trangThai = request.getParameter("trangThai");
        String tangStr = request.getParameter("tang");
        String loaiVanPhong = request.getParameter("loaiVanPhong");
        String giaThueStr = request.getParameter("giaThue");
        String ngayBatDauStr = request.getParameter("ngayBatDau");
        String ngayKetThucStr = request.getParameter("ngayKetThuc");

        String error = validateInput(maMb, dienTichStr, tangStr, giaThueStr, ngayBatDauStr, ngayKetThucStr);
        double dienTich = Double.parseDouble(dienTichStr);
        int tang = Integer.parseInt(tangStr);
        double giaThue = Double.parseDouble(giaThueStr);

        MatBang matBang = new MatBang(maMb, dienTich, trangThai, tang, loaiVanPhong, giaThue,
                ngayBatDauStr, ngayKetThucStr);

        if (matBangDAO.existsById(maMb)) {
            request.setAttribute("error", " Mặt bằng đã tồn tại trong cơ sở dữ liệu!");
            showCreateForm(request, response);
        } else {
            matBangDAO.insert(matBang);
            response.sendRedirect("matbang?action=list");
        }
    }

    private String validateInput(String maMb, String dienTichStr, String tangStr,
                                 String giaThueStr, String ngayBatDauStr, String ngayKetThucStr) {
        // Mã mặt bằng validate
        if (maMb == null || !maMb.matches("^[A-Z0-9-]+$")) {
            return " Mã mặt bằng phải đúng định dạng XXX-XX-XX (Với X là số hoặc các kí tự alphabet viết hoa.).";
        }

        // Điều kiện diện tích
        try {
            double dt = Double.parseDouble(dienTichStr);
            if (dt <= 20) return "Diện tích phải lớn hơn 20m².";
        } catch (NumberFormatException e) {
            return "Diện tích không hợp lệ.";
        }

        // Điều kiện Tầng
        try {
            int t = Integer.parseInt(tangStr);
            if (t < 1 || t > 15) return "Tầng chỉ từ 1 đến 15.";
        } catch (NumberFormatException e) {
            return "Tầng không hợp lệ.";
        }

        // Điều kiện Giá thuê
        try {
            double g = Double.parseDouble(giaThueStr);
            if (g <= 1000000) return "Giá thuê phải > 1.000.000 VNĐ";
        } catch (NumberFormatException e) {
            return "Giá thuê không hợp lệ.";
        }

        // Ngày bắt đầu & kết thúc
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        try {
            Date start = sdf.parse(ngayBatDauStr);
            Date end = sdf.parse(ngayKetThucStr);

            Calendar cal = Calendar.getInstance();
            cal.setTime(start);
            cal.add(Calendar.MONTH, 6);
            Date minEnd = cal.getTime();

            if (end.before(minEnd)) {
                return "Ngày bắt đầu phải nhỏ hơn ngày kết thúc ít nhất 6 tháng.";
            }
        } catch (ParseException e) {
            return "Định dạng ngày phải dd/MM/yyyy.";
        }

        return null;
    }

    private void deleteMatBang(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String maMb = request.getParameter("maMb");
        if (maMb != null) {
            matBangDAO.delete(maMb);
        }
        response.sendRedirect("matbang?action=list");
    }

    private void searchMatBang(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String loai = request.getParameter("loai");
        String giaStr = request.getParameter("gia");
        String tangStr = request.getParameter("tang");

        Double gia = null;
        Integer tang = null;

        try {
            if (giaStr != null && !giaStr.isEmpty()) gia = Double.parseDouble(giaStr);
        } catch (NumberFormatException ignored) {
        }

        try {
            if (tangStr != null && !tangStr.isEmpty()) tang = Integer.parseInt(tangStr);
        } catch (NumberFormatException ignored) {
        }

        List<MatBang> list = matBangDAO.search(loai, gia, tang);
        request.setAttribute("listMatBang", list);
        RequestDispatcher dispatcher = request.getRequestDispatcher("matbang/list.jsp");
        dispatcher.forward(request, response);
    }
}
