// src/main/java/com/example/datn_v2/entity/ChiTietDieuTri.java
package com.example.datn_v2.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="ChiTietDieuTri")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ChiTietDieuTri {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="ID_DieuTri") private Integer idDieuTri;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ID_KhachHang", nullable=false)
    private KhachHang khachHang;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ID_DichVu", nullable=false)
    private DichVu dichVu;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ID_BacSi", nullable=false)
    private NhanSu bacSi;

    @Column(name="NgayDieuTri", nullable=false) private java.time.LocalDate ngayDieuTri;
    @Column(name="SoLuong", nullable=false) private Integer soLuong;
    @Column(name="DonGia", nullable=false, precision=15, scale=2) private java.math.BigDecimal donGia;

    @Column(name="TrangThai", nullable=false, columnDefinition="NVARCHAR(50)") private String trangThai;
}