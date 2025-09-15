// src/main/java/com/example/datn_v2/entity/PhieuThu.java
package com.example.datn_v2.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name="PhieuThu")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PhieuThu {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="ID_PhieuThu") private Integer idPhieuThu;

    @Column(name="MaPhieu", length=50, nullable=false, unique=true) private String maPhieu;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ID_KhachHang", nullable=false)
    private KhachHang khachHang;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ID_NguoiTao", nullable=false)
    private NhanSu nguoiTao;

    @Column(name="SoTien", nullable=false, precision=15, scale=2) private java.math.BigDecimal soTien;
    @Column(name="HinhThucTT", nullable=false, columnDefinition="NVARCHAR(50)") private String hinhThucTT;
    @Column(name="NoiDung", columnDefinition="NVARCHAR(MAX)") private String noiDung;
    @Column(name="NgayLap", nullable=false) private java.time.LocalDateTime ngayLap;
    @Column(name="TrangThai", nullable=false, columnDefinition="NVARCHAR(50)") private String trangThai;
}
