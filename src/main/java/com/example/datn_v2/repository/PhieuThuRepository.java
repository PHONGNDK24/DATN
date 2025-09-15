// src/main/java/com/example/datn_v2/repository/PhieuThuRepository.java
package com.example.datn_v2.repository;

import com.example.datn_v2.entity.PhieuThu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface PhieuThuRepository extends JpaRepository<PhieuThu, Integer> {
//    long countByIdKhachHang(Integer idKh);
//
//    @Query("select coalesce(sum(p.soTien), 0) from PhieuThu p where p.idKhachHang = :idKh")
//    BigDecimal sumSoTienByKhachHang(Integer idKh);
//
//    @Query("select coalesce(sum(p.soTien), 0) from PhieuThu p where p.idKhachHang = :idKh and p.trangThai = 'Hoàn thành'")
//    BigDecimal sumDaThuHoanThanh(Integer idKh);
//
//    @Query("select coalesce(sum(p.soTien), 0) from PhieuThu p where p.idKhachHang = :idKh and p.trangThai = 'Hoàn thành' and p.hinhThucTT = :ht")
//    BigDecimal sumDaThuTheoHinhThuc(Integer idKh, String ht);
//
//    List<PhieuThu> findTop5ByIdKhachHangOrderByNgayLapDesc(Integer idKh);

    boolean existsByMaPhieu(String maPhieu);
}
