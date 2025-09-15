package com.example.datn_v2.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="KhachHang")
@Getter @Setter @NoArgsConstructor
@AllArgsConstructor
@Builder
public class KhachHang {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="ID_KhachHang") private Integer idKhachHang;
    @Column(name="HoTen", nullable=false, columnDefinition="NVARCHAR(255)") private String hoTen;
}