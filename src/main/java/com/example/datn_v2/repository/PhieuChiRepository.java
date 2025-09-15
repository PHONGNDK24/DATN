package com.example.datn_v2.repository;


import com.example.datn_v2.entity.PhieuChi;
import org.springframework.data.jpa.repository.*;

public interface PhieuChiRepository extends JpaRepository<PhieuChi, Integer> {

    boolean existsByMaPhieu(String maPhieu);
}
