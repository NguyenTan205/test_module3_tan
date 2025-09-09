package vn.codegym.quan_li_mat_bang.model;

public class MatBang {
    private String maMb;
    private double dienTich;
    private String trangThai;
    private int tang;
    private String loaiVanPhong;
    private double giaThue;
    private String ngayBatDau;
    private String ngayKetThuc;

    public MatBang() {
    }

    public MatBang(String maMb, double dienTich, String trangThai, int tang, String loaiVanPhong, double giaThue, String ngayBatDau, String ngayKetThuc) {
        this.setMaMb(maMb);
        this.setDienTich(dienTich);
        this.setTrangThai(trangThai);
        this.setTang(tang);
        this.setLoaiVanPhong(loaiVanPhong);
        this.setGiaThue(giaThue);
        this.setNgayBatDau(ngayBatDau);
        this.setNgayKetThuc(ngayKetThuc);
    }

    public String getMaMb() {
        return maMb;
    }

    public void setMaMb(String maMb) {
        this.maMb = maMb;
    }

    public double getDienTich() {
        return dienTich;
    }

    public void setDienTich(double dienTich) {
        this.dienTich = dienTich;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public int getTang() {
        return tang;
    }

    public void setTang(int tang) {
        this.tang = tang;
    }

    public String getLoaiVanPhong() {
        return loaiVanPhong;
    }

    public void setLoaiVanPhong(String loaiVanPhong) {
        this.loaiVanPhong = loaiVanPhong;
    }

    public double getGiaThue() {
        return giaThue;
    }

    public void setGiaThue(double giaThue) {
        this.giaThue = giaThue;
    }

    public String getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(String ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public String getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(String ngayKetThuc) {
        this.ngayKetThuc = ngayKetThuc;
    }
}
