package com.example.datn_v2.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "NhanSu")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class NhanSu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_NhanSu")
    private Integer idNhanSu;

    @Column(name = "HoTen", nullable = false, columnDefinition = "NVARCHAR(255)")
    private String hoTen;

    @Column(name = "SoDienThoai", length = 15)
    private String soDienThoai;

    @Column(name = "Email", unique = true)
    private String email;

    @Column(name = "MatKhau", nullable = false, columnDefinition = "NVARCHAR(255)")
    private String matKhau;

    @Column(name = "VaiTro", nullable = false, columnDefinition = "NVARCHAR(50)")
    private String vaiTro;

    // <== Tên thuộc tính là "active", map vào cột IsActive
    @Column(name = "IsActive")
    private Boolean active = true;
}

