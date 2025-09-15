//package com.example.datn_v2.service.impl;
//
//import com.example.datn_v2.dto.KhachHangRequest;
//import com.example.datn_v2.entity.KhachHang;
//import com.example.datn_v2.entity.NhanSu;
//import com.example.datn_v2.repository.KhachHangRepository;
//import com.example.datn_v2.repository.NhanSuRepository;
//import com.example.datn_v2.service.KhachHangService;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//
//@Service
//@Transactional
//public class KhachHangServiceImpl implements KhachHangService {
//
//
//    private final KhachHangRepository khRepo;
//    private final NhanSuRepository nsRepo;
//
//
//    public KhachHangServiceImpl(KhachHangRepository khRepo, NhanSuRepository nsRepo) {
//        this.khRepo = khRepo;
//        this.nsRepo = nsRepo;
//    }
//
//
//    @Override
//    public Page<KhachHang> search(String q, Pageable pageable) {
//        if (q == null || q.isBlank()) {
//            return khRepo.findAll(pageable);
//        }
//        return khRepo.findByHoTenContainingIgnoreCaseOrSoDienThoaiContainingIgnoreCase(q, q, pageable);
//    }
//
//
//    @Override
//    public KhachHang create(KhachHangRequest req) {
//        KhachHang kh = new KhachHang();
//        apply(kh, req);
//        return khRepo.save(kh);
//    }
//
//
//    @Override
//    public java.util.Optional<KhachHang> findById(Integer id) {
//        return khRepo.findById(id);
//    }
//
//
//    @Override
//    public KhachHang update(Integer id, KhachHangRequest req) {
//        KhachHang kh = khRepo.findById(id).orElseThrow();
//        apply(kh, req);
//        return khRepo.save(kh);
//    }
//
//
//    @Override
//    public void delete(Integer id) {
//        khRepo.deleteById(id);
//    }
//
//
//    private void apply(KhachHang kh, KhachHangRequest req) {
//        kh.setHoTen(req.getHoTen());
//        kh.setSoDienThoai(req.getSoDienThoai());
//        kh.setGioiTinh(req.getGioiTinh());
//        kh.setNgaySinh(req.getNgaySinh());
//        kh.setDiaChi(req.getDiaChi());
//        kh.setNgheNghiep(req.getNgheNghiep());
//        kh.setEmail(req.getEmail());
//        kh.setCccd(req.getCccd());
//        kh.setTienSuBenh(req.getTienSuBenh());
//        kh.setGhiChuChung(req.getGhiChuChung());
//        if (req.getIdNhanSuPhuTrach() != null) {
//            NhanSu ns = nsRepo.findById(req.getIdNhanSuPhuTrach())
//                    .orElseThrow();
//            kh.setNhanSuPhuTrach(ns); // quan hệ để hiển thị TÊN
//        } else {
//            kh.setNhanSuPhuTrach(null);
//        }
//    }
//}