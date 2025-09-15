package com.example.datn_v2.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PaymentsDtos {
    public record PhieuThuDto(
            Integer id, String maPhieu, String tenKhachHang, String tenNguoiTao,
            BigDecimal soTien, String hinhThucTT, String trangThai,
            String noiDung, LocalDateTime ngayLap, String soTienFmt, String ngayLapFmt){}

    public record PhieuChiDto(
            Integer id, String maPhieu, String tenNguoiTao, String tenKhoanChi,
            BigDecimal soTien, LocalDateTime ngayLap, String ghiChu,
            String soTienFmt, String ngayLapFmt){}

    public record PhanBoDto(
            Integer idPhieuThu, String maPhieu, String tenKhachHang,
            Integer idDieuTri, String moTaDieuTri, BigDecimal soTienPhanBo, String soTienFmt){}

    public record DieuTriLiteDto(
            Integer id, LocalDate ngay, String khachHang, String dichVu, String bacSi){}
}
