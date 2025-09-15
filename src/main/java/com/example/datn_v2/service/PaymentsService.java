// src/main/java/com/example/datn_v2/service/PaymentsService.java
package com.example.datn_v2.service;
import com.example.datn_v2.dto.*;
import com.example.datn_v2.entity.*;
import com.example.datn_v2.entity.id.ThanhToanDieuTriId;
import java.util.List;

public interface PaymentsService {
    // listing DTO
    List<PaymentsDtos.PhieuThuDto> listPhieuThu();
    List<PaymentsDtos.PhieuChiDto> listPhieuChi();
    List<PaymentsDtos.PhanBoDto> listPhanBo();
    List<PaymentsDtos.DieuTriLiteDto> listDieuTriLite();

    // CRUD PhieuThu
    PhieuThu createPhieuThu(PhieuThu x);
    PhieuThu updatePhieuThu(Integer id, PhieuThu x);
    void deletePhieuThu(Integer id);

    // CRUD PhieuChi
    PhieuChi createPhieuChi(PhieuChi x);
    PhieuChi updatePhieuChi(Integer id, PhieuChi x);
    void deletePhieuChi(Integer id);

    // CRUD Phân bổ
    ThanhToanDieuTri upsertPhanBo(ThanhToanDieuTri x);
    void deletePhanBo(ThanhToanDieuTriId id);
}
