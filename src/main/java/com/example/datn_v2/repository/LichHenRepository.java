// src/main/java/com/example/datn_v2/repository/LichHenRepository.java
package com.example.datn_v2.repository;

import com.example.datn_v2.entity.LichHen;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface LichHenRepository extends JpaRepository<LichHen, Integer> {
  }
