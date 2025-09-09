package vn.codegym.quan_li_mat_bang.service;

import vn.codegym.quan_li_mat_bang.model.MatBang;

import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MatBangDAO implements IMatBangDAO {
    private final String jdbcURL = "jdbc:mysql://localhost:3306/mat_bang";
    private final String jdbcUsername = "root";
    private final String jdbcPassword = "Tan23051994";

    private final SimpleDateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy");
    private final SimpleDateFormat sqlFormat = new SimpleDateFormat("yyyy-MM-dd");

    private static final String INSERT_SQL = "INSERT INTO mat_bang (ma_mb, dien_tich, trang_thai, tang, loai_van_phong, gia_thue, ngay_bat_dau, ngay_ket_thuc) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String DELETE_SQL = "DELETE FROM mat_bang WHERE ma_mb = ?";
    private static final String SELECT_ALL_SQL = "SELECT * FROM mat_bang ORDER BY dien_tich ASC";
    private static final String EXISTS_SQL = "SELECT 1 FROM mat_bang WHERE ma_mb = ?";

    public MatBangDAO() {
    }

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new SQLException(e);
        }
    }

    private String toSqlDate(String date) {
        try {
            Date d = inputFormat.parse(date);
            return sqlFormat.format(d);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    private String toDisplayDate(Date date) {
        if (date == null) return null;
        return inputFormat.format(date);
    }

    @Override
    public boolean insert(MatBang mb) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {
            ps.setString(1, mb.getMaMb());
            ps.setDouble(2, mb.getDienTich());
            ps.setString(3, mb.getTrangThai());
            ps.setInt(4, mb.getTang());
            ps.setString(5, mb.getLoaiVanPhong());
            ps.setDouble(6, mb.getGiaThue());
            ps.setString(7, toSqlDate(mb.getNgayBatDau()));
            ps.setString(8, toSqlDate(mb.getNgayKetThuc()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(String maMb) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setString(1, maMb);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<MatBang> selectAll() {
        List<MatBang> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_SQL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToMatBang(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean existsById(String maMb) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(EXISTS_SQL)) {
            ps.setString(1, maMb);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<MatBang> search(String loaiVanPhong, Double maxGiaThue, Integer tang) {
        List<MatBang> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM mat_bang WHERE 1=1");
        if (loaiVanPhong != null && !loaiVanPhong.isEmpty()) sql.append(" AND loai_van_phong LIKE ?");
        if (maxGiaThue != null) sql.append(" AND gia_thue <= ?");
        if (tang != null) sql.append(" AND tang = ?");
        sql.append(" ORDER BY dien_tich ASC");

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int idx = 1;
            if (loaiVanPhong != null && !loaiVanPhong.isEmpty()) ps.setString(idx++, "%" + loaiVanPhong + "%");
            if (maxGiaThue != null) ps.setDouble(idx++, maxGiaThue);
            if (tang != null) ps.setInt(idx++, tang);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToMatBang(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private MatBang mapResultSetToMatBang(ResultSet rs) throws SQLException {
        MatBang mb = new MatBang();
        mb.setMaMb(rs.getString("ma_mb"));
        mb.setDienTich(rs.getDouble("dien_tich"));
        mb.setTrangThai(rs.getString("trang_thai"));
        mb.setTang(rs.getInt("tang"));
        mb.setLoaiVanPhong(rs.getString("loai_van_phong"));
        mb.setGiaThue(rs.getDouble("gia_thue"));
        Date start = rs.getDate("ngay_bat_dau");
        Date end = rs.getDate("ngay_ket_thuc");
        mb.setNgayBatDau(toDisplayDate(start));
        mb.setNgayKetThuc(toDisplayDate(end));
        return mb;
    }
}
