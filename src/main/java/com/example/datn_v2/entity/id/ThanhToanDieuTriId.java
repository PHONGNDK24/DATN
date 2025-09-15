package com.example.datn_v2.entity.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class ThanhToanDieuTriId implements java.io.Serializable {
    @Column(name="ID_PhieuThu") private Integer idPhieuThu;
    @Column(name="ID_DieuTri")  private Integer idDieuTri;
}
