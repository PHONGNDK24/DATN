package com.example.datn_v2.repository;

import com.example.datn_v2.entity.KhachHang;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface KhachHangRepository extends JpaRepository<KhachHang, Integer> {
//    Page<KhachHang> findByHoTenContainingIgnoreCaseOrSoDienThoaiContainingIgnoreCase(
//            String hoTen, String sdt, Pageable pageable
//    );
}