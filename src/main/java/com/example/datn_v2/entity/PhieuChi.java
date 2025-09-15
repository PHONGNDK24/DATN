// src/main/java/com/example/datn_v2/entity/PhieuChi.java
package com.example.datn_v2.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name="PhieuChi")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PhieuChi {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="ID_PhieuChi") private Integer idPhieuChi;

    @Column(name="MaPhieu", length=50, nullable=false, unique=true) private String maPhieu;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ID_NguoiTao", nullable=false)
    private NhanSu nguoiTao;

    @Column(name="TenKhoanChi", nullable=false, columnDefinition="NVARCHAR(255)") private String tenKhoanChi;
    @Column(name="SoTien", nullable=false, precision=15, scale=2) private java.math.BigDecimal soTien;
    @Column(name="NgayLap", nullable=false) private java.time.LocalDateTime ngayLap;
    @Column(name="GhiChu", columnDefinition="NVARCHAR(MAX)") private String ghiChu;
}
