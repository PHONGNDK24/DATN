// src/main/java/com/example/datn_v2/service/impl/PaymentsServiceImpl.java
package com.example.datn_v2.service.impl;

import com.example.datn_v2.dto.PaymentsDtos;
import com.example.datn_v2.entity.*;
import com.example.datn_v2.entity.id.ThanhToanDieuTriId;
import com.example.datn_v2.repository.*;
import com.example.datn_v2.service.PaymentsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentsServiceImpl implements PaymentsService {

    private final PhieuThuRepository phieuThuRepo;
    private final PhieuChiRepository phieuChiRepo;
    private final ChiTietDieuTriRepository dieuTriRepo;
    private final ThanhToanDieuTriRepository phanBoRepo;

    // Các giá trị hợp lệ theo CHECK constraint trong SQL
    private static final Set<String> HTTT = Set.of("Tiền mặt", "Chuyển khoản", "Thẻ");
    private static final Set<String> TRANG_THAI_PT = Set.of("Hoàn thành", "Đã hủy");

    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private String money(BigDecimal v) {
        if (v == null) return "0";
        return NumberFormat.getInstance(new Locale("vi", "VN")).format(v);
    }

    private String dtfmt(LocalDateTime t) {
        return t == null ? "" : t.format(DTF);
    }

    private String norm(String s) {
        return s == null ? null : s.trim();
    }

    // =================== LISTINGS (DTO) ===================
    @Override
    @Transactional(readOnly = true)
    public List<PaymentsDtos.PhieuThuDto> listPhieuThu() {
        return phieuThuRepo.findAll(Sort.by(Sort.Direction.DESC, "ngayLap"))
                .stream()
                .map(x -> new PaymentsDtos.PhieuThuDto(
                        x.getIdPhieuThu(),
                        x.getMaPhieu(),
                        x.getKhachHang() != null ? x.getKhachHang().getHoTen() : "",
                        x.getNguoiTao() != null ? x.getNguoiTao().getHoTen() : "",
                        x.getSoTien(),
                        x.getHinhThucTT(),
                        x.getTrangThai(),
                        x.getNoiDung(),
                        x.getNgayLap(),
                        money(x.getSoTien()),
                        dtfmt(x.getNgayLap())
                ))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentsDtos.PhieuChiDto> listPhieuChi() {
        return phieuChiRepo.findAll(Sort.by(Sort.Direction.DESC, "ngayLap"))
                .stream()
                .map(x -> new PaymentsDtos.PhieuChiDto(
                        x.getIdPhieuChi(),
                        x.getMaPhieu(),
                        x.getNguoiTao() != null ? x.getNguoiTao().getHoTen() : "",
                        x.getTenKhoanChi(),
                        x.getSoTien(),
                        x.getNgayLap(),
                        x.getGhiChu(),
                        money(x.getSoTien()),
                        dtfmt(x.getNgayLap())
                ))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentsDtos.PhanBoDto> listPhanBo() {
        return phanBoRepo.findAll()
                .stream()
                .map(x -> {
                    var p = x.getPhieuThu();
                    var d = x.getDieuTri();
                    var moTa = "Điều trị #" + d.getIdDieuTri() + " - " +
                            d.getDichVu().getTenDichVu() + " - " + d.getKhachHang().getHoTen();
                    return new PaymentsDtos.PhanBoDto(
                            p.getIdPhieuThu(),
                            p.getMaPhieu(),
                            p.getKhachHang().getHoTen(),
                            d.getIdDieuTri(),
                            moTa,
                            x.getSoTienPhanBo(),
                            money(x.getSoTienPhanBo())
                    );
                })
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentsDtos.DieuTriLiteDto> listDieuTriLite() {
        return dieuTriRepo.findAll(Sort.by(Sort.Direction.DESC, "ngayDieuTri"))
                .stream()
                .map(d -> new PaymentsDtos.DieuTriLiteDto(
                        d.getIdDieuTri(),
                        d.getNgayDieuTri(),
                        d.getKhachHang().getHoTen(),
                        d.getDichVu().getTenDichVu(),
                        d.getBacSi().getHoTen()
                ))
                .toList();
    }

    // =================== CRUD PHIẾU THU ===================
    @Override
    public PhieuThu createPhieuThu(PhieuThu x) {
        x.setIdPhieuThu(null);
        x.setHinhThucTT(norm(x.getHinhThucTT()));
        x.setTrangThai(norm(x.getTrangThai()));
        if (!HTTT.contains(x.getHinhThucTT())) throw new IllegalArgumentException("Hình thức TT không hợp lệ");
        if (!TRANG_THAI_PT.contains(x.getTrangThai())) throw new IllegalArgumentException("Trạng thái không hợp lệ");
        if (phieuThuRepo.existsByMaPhieu(x.getMaPhieu())) throw new IllegalArgumentException("Mã phiếu thu đã tồn tại");
        if (x.getNgayLap() == null) x.setNgayLap(LocalDateTime.now());
        return phieuThuRepo.save(x);
    }

    @Override
    public PhieuThu updatePhieuThu(Integer id, PhieuThu x) {
        var e = phieuThuRepo.findById(id).orElseThrow();
        var ma = norm(x.getMaPhieu());
        var httt = norm(x.getHinhThucTT());
        var tt = norm(x.getTrangThai());

        if (!Objects.equals(e.getMaPhieu(), ma) && phieuThuRepo.existsByMaPhieu(ma))
            throw new IllegalArgumentException("Mã phiếu thu đã tồn tại");
        if (!HTTT.contains(httt)) throw new IllegalArgumentException("Hình thức TT không hợp lệ");
        if (!TRANG_THAI_PT.contains(tt)) throw new IllegalArgumentException("Trạng thái không hợp lệ");

        e.setMaPhieu(ma);
        e.setKhachHang(x.getKhachHang());
        e.setNguoiTao(x.getNguoiTao());
        e.setSoTien(x.getSoTien());
        e.setHinhThucTT(httt);
        e.setNoiDung(x.getNoiDung());
        e.setNgayLap(x.getNgayLap() != null ? x.getNgayLap() : e.getNgayLap());
        e.setTrangThai(tt);
        return phieuThuRepo.save(e);
    }

    @Override
    public void deletePhieuThu(Integer id) {
        phieuThuRepo.delete(phieuThuRepo.findById(id).orElseThrow());
    }

    // =================== CRUD PHIẾU CHI ===================
    @Override
    public PhieuChi createPhieuChi(PhieuChi x) {
        x.setIdPhieuChi(null);
        if (phieuChiRepo.existsByMaPhieu(x.getMaPhieu())) throw new IllegalArgumentException("Mã phiếu chi đã tồn tại");
        if (x.getNgayLap() == null) x.setNgayLap(LocalDateTime.now());
        return phieuChiRepo.save(x);
    }

    @Override
    public PhieuChi updatePhieuChi(Integer id, PhieuChi x) {
        var e = phieuChiRepo.findById(id).orElseThrow();
        var ma = norm(x.getMaPhieu());
        if (!Objects.equals(e.getMaPhieu(), ma) && phieuChiRepo.existsByMaPhieu(ma))
            throw new IllegalArgumentException("Mã phiếu chi đã tồn tại");

        e.setMaPhieu(ma);
        e.setNguoiTao(x.getNguoiTao());
        e.setTenKhoanChi(x.getTenKhoanChi());
        e.setSoTien(x.getSoTien());
        e.setNgayLap(x.getNgayLap() != null ? x.getNgayLap() : e.getNgayLap());
        e.setGhiChu(x.getGhiChu());
        return phieuChiRepo.save(e);
    }

    @Override
    public void deletePhieuChi(Integer id) {
        phieuChiRepo.delete(phieuChiRepo.findById(id).orElseThrow());
    }

    // =================== UPSERT/XÓA PHÂN BỔ ===================
    @Override
    public ThanhToanDieuTri upsertPhanBo(ThanhToanDieuTri x) {
        if (x.getId() == null)
            throw new IllegalArgumentException("Thiếu khóa ghép (ID_PhieuThu, ID_DieuTri)");

        // Đảm bảo quan hệ @MapsId gắn đúng entity được quản lý (managed)
        var ptRef = phieuThuRepo.getReferenceById(x.getId().getIdPhieuThu());
        var dtRef = dieuTriRepo.getReferenceById(x.getId().getIdDieuTri());
        x.setPhieuThu(ptRef);
        x.setDieuTri(dtRef);

        if (x.getSoTienPhanBo() == null || x.getSoTienPhanBo().compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Số tiền phân bổ không hợp lệ");

        return phanBoRepo.save(x);
    }

    @Override
    public void deletePhanBo(ThanhToanDieuTriId id) {
        phanBoRepo.delete(phanBoRepo.findById(id).orElseThrow());
    }
}
