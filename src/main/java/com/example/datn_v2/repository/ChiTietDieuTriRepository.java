// src/main/java/com/example/datn_v2/repository/ChiTietDieuTriRepository.java
package com.example.datn_v2.repository;

import com.example.datn_v2.entity.ChiTietDieuTri;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface ChiTietDieuTriRepository extends JpaRepository<ChiTietDieuTri, Integer> {
//    long countByIdKhachHang(Integer idKh);
//    List<ChiTietDieuTri> findByIdKhachHangOrderByNgayDieuTriDesc(Integer idKh, Pageable pageable);
//
//    // Tổng trước giảm: ∑ (SoLuong * DonGia)
//    @Query(value = "select coalesce(sum(SoLuong * DonGia), 0) from ChiTietDieuTri where ID_KhachHang = :idKh", nativeQuery = true)
//    BigDecimal sumTruocGiam(Integer idKh);
//
//    // Tổng giảm giá: ∑ GiamGia
//    @Query(value = "select coalesce(sum(GiamGia), 0) from ChiTietDieuTri where ID_KhachHang = :idKh", nativeQuery = true)
//    BigDecimal sumGiamGia(Integer idKh);
//
//    // Tổng sau giảm: ∑ TongChiPhi (cột computed)
//    @Query(value = "select coalesce(sum(TongChiPhi), 0) from ChiTietDieuTri where ID_KhachHang = :idKh", nativeQuery = true)
//    BigDecimal sumSauGiam(Integer idKh);

    // Lấy các điều trị theo KH, sắp xếp ngày điều trị giảm dần, có phân trang
    //List<ChiTietDieuTri> findByKhachHang_IdKhachHangOrderByNgayDieuTriDesc(Integer idKhachHang, Pageable pageable);

    // (tuỳ chọn) nếu cần lấy tất cả không phân trang:
    //List<ChiTietDieuTri> findByKhachHang_IdKhachHangOrderByNgayDieuTriDesc(Integer idKhachHang);

    // Nếu CẦN lọc theo khách hàng, dùng đường dẫn thuộc tính:
    Page<ChiTietDieuTri> findByKhachHang_IdKhachHangOrderByNgayDieuTriDesc(Integer idKhachHang, Pageable pageable);

}
