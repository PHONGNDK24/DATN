package com.example.datn_v2.repository;


import com.example.datn_v2.entity.NhanSu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NhanSuRepository extends JpaRepository<NhanSu, Integer> {
    // dùng tên thuộc tính "active"
    List<NhanSu> findByActiveTrueOrderByHoTenAsc();
}
