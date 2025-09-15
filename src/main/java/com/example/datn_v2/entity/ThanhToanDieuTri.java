// src/main/java/com/example/datn_v2/entity/ThanhToanDieuTri.java
package com.example.datn_v2.entity;
import com.example.datn_v2.entity.id.ThanhToanDieuTriId;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity @Table(name="ThanhToan_DieuTri")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ThanhToanDieuTri {
    @EmbeddedId private ThanhToanDieuTriId id;

    @MapsId("idPhieuThu")
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ID_PhieuThu")
    private PhieuThu phieuThu;

    @MapsId("idDieuTri")
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="ID_DieuTri")
    private ChiTietDieuTri dieuTri;

    @Column(name="SoTienPhanBo", nullable=false, precision=15, scale=2)
    private java.math.BigDecimal soTienPhanBo;
}
