package com.example.datn_v2.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity @Table(name="DichVu")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DichVu {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="ID_DichVu") private Integer idDichVu;
    @Column(name="TenDichVu", nullable=false, columnDefinition="NVARCHAR(255)") private String tenDichVu;
}