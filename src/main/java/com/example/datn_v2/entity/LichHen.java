// src/main/java/com/example/datn_v2/entity/LichHen.java
package com.example.datn_v2.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="LichHen")
@Getter @Setter
public class LichHen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ID_LichHen")
    private Integer id;

    @Column(name="ID_KhachHang", nullable=false)
    private Integer idKhachHang;

    @Column(name="ID_BacSi")
    private Integer idBacSi;

    @Column(name="ID_NguoiDat")
    private Integer idNguoiDat;

    @Column(name="ThoiGianBatDau", nullable=false)
    private LocalDateTime thoiGianBatDau;

    @Column(name="ThoiGianKetThuc", nullable=false)
    private LocalDateTime thoiGianKetThuc;

    @Column(name="NoiDung", columnDefinition="NVARCHAR(MAX)")
    private String noiDung;

    @Column(name="PhanLoai")
    private String phanLoai;

    @Column(name="LoaiLichHen")
    private String loaiLichHen;

    @Column(name="GhiChu", columnDefinition="NVARCHAR(MAX)")
    private String ghiChu;

    @Column(name="LyDoHuyHen", columnDefinition="NVARCHAR(MAX)")
    private String lyDoHuyHen;

    @Column(name="TrangThai", nullable=false)
    private String trangThai;

    @Column(name="NgayTao", nullable=false)
    private LocalDateTime ngayTao;
}
