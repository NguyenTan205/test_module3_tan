package vn.codegym.quan_li_mat_bang.service;

import vn.codegym.quan_li_mat_bang.model.MatBang;

import java.util.List;

public interface IMatBangDAO {
    boolean insert(MatBang matBang);

    boolean delete(String maMb);

    List<MatBang> selectAll();

    boolean existsById(String maMb);

    List<MatBang> search(String loaiVanPhong, Double maxGiaThue, Integer tang);
}
