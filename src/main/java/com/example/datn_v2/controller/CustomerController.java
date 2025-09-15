//// src/main/java/com/example/datn_v2/controller/CustomerController.java
//package com.example.datn_v2.controller;
//
//import com.example.datn_v2.dto.KhachHangRequest;
//import com.example.datn_v2.entity.KhachHang;
//import com.example.datn_v2.repository.ChiTietDieuTriRepository;
//import com.example.datn_v2.repository.LichHenRepository;
//import com.example.datn_v2.repository.NhanSuRepository;
//import com.example.datn_v2.repository.PhieuThuRepository;
//import com.example.datn_v2.service.KhachHangService;
//import jakarta.validation.Valid;
//import org.springframework.dao.DataIntegrityViolationException;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//
//@Controller
//@RequestMapping("/khach-hang")
//public class CustomerController {
//
//    private final KhachHangService service;
//    private final NhanSuRepository nsRepo;
//    private final PhieuThuRepository phieuThuRepo;
//    private final LichHenRepository lichHenRepo;
//    private final ChiTietDieuTriRepository dieuTriRepo;
//
//    public CustomerController(KhachHangService service, NhanSuRepository nsRepo, PhieuThuRepository phieuThuRepo,
//                              LichHenRepository lichHenRepo, ChiTietDieuTriRepository dieuTriRepo) {
//        this.service = service;
//        this.nsRepo = nsRepo;
//        this.phieuThuRepo = phieuThuRepo;
//        this.lichHenRepo = lichHenRepo;
//        this.dieuTriRepo = dieuTriRepo;
//    }
//
//    @GetMapping
//    public String list(@RequestParam(value = "q", required = false) String q,
//                       @RequestParam(value = "page", defaultValue = "0") int page,
//                       Model model) {
//        Page<KhachHang> pageData = service.search(q, PageRequest.of(page, 25));
//        model.addAttribute("q", q);
//        model.addAttribute("pageData", pageData);
//        model.addAttribute("nhanSuList", nsRepo.findByIsActiveTrueOrderByHoTenAsc());
//        model.addAttribute("kh", null);
//        return "customers/list";
//    }
//
//    // ---------- FORM (HTML) ----------
//    @GetMapping("/new")
//    public String addForm(@ModelAttribute("req") KhachHangRequest req, Model model) {
//        model.addAttribute("req", new KhachHangRequest());
//        model.addAttribute("nhanSuList", nsRepo.findByIsActiveTrueOrderByHoTenAsc());
//        return "customers/add :: modalForm"; // <<--- trả fragment
//    }
//
//    @GetMapping("/{id}/edit")
//    public String editForm(@PathVariable Integer id, Model model) {
//        KhachHang kh = service.findById(id).orElseThrow();
//        KhachHangRequest req = new KhachHangRequest();
//        req.setHoTen(kh.getHoTen());
//        req.setSoDienThoai(kh.getSoDienThoai());
//        req.setGioiTinh(kh.getGioiTinh());
//        req.setNgaySinh(kh.getNgaySinh());
//        req.setDiaChi(kh.getDiaChi());
//        req.setNgheNghiep(kh.getNgheNghiep());
//        req.setEmail(kh.getEmail());
//        req.setCccd(kh.getCccd());
//        req.setTienSuBenh(kh.getTienSuBenh());
//        req.setGhiChuChung(kh.getGhiChuChung());
//        if (kh.getNhanSuPhuTrach() != null) req.setIdNhanSuPhuTrach(kh.getNhanSuPhuTrach().getId());
//
//        model.addAttribute("id", id);
//        model.addAttribute("req", req);
//        model.addAttribute("nhanSuList", nsRepo.findByIsActiveTrueOrderByHoTenAsc());
//        return "customers/edit :: modalForm"; // <<--- trả fragment
//    }
//
//    // ---------- API (AJAX) ----------
//    @PostMapping
//    public ResponseEntity<?> create(@Valid @ModelAttribute("req") KhachHangRequest req, BindingResult br) {
//        if (br.hasErrors()) return ResponseEntity.badRequest().body(br.getAllErrors());
//        try {
//            var saved = service.create(req);
//            return ResponseEntity.ok(saved.getId());
//        } catch (DataIntegrityViolationException e) {
//            return ResponseEntity.status(409).body("Số điện thoại đã tồn tại");
//        }
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<?> update(@PathVariable Integer id,
//                                    @Valid @ModelAttribute("req") KhachHangRequest req, BindingResult br) {
//        if (br.hasErrors()) return ResponseEntity.badRequest().body(br.getAllErrors());
//        try {
//            service.update(id, req);
//            return ResponseEntity.ok().build();
//        } catch (DataIntegrityViolationException e) {
//            return ResponseEntity.status(409).body("Số điện thoại đã tồn tại");
//        }
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteAjax(@PathVariable Integer id) {
//        service.delete(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    // Tương thích form POST /{id}/delete sẵn có (nếu submit không qua JS)
//    @PostMapping("/{id}/delete")
//    public String deletePost(@PathVariable Integer id,
//                             @RequestParam(value = "q", required = false) String q,
//                             @RequestParam(value = "page", defaultValue = "0") int page) {
//        service.delete(id);
//        return "redirect:/khach-hang?page=" + page + (q != null ? "&q=" + q : "");
//    }
//    @GetMapping("/{id}")
//    public String detail(@PathVariable Integer id,
//                         @RequestParam(value = "tab", defaultValue = "overview") String tab,
//                         Model model) {
//        KhachHang kh = service.findById(id).orElseThrow();
//        model.addAttribute("kh", kh);
//        model.addAttribute("tab", tab);
//
//        if ("overview".equalsIgnoreCase(tab)) {
//            // ======= TỔNG HỢP ĐIỀU TRỊ =======
//            BigDecimal tongTruocGiam = dieuTriRepo.sumTruocGiam(id);
//            BigDecimal tongGiamGia   = dieuTriRepo.sumGiamGia(id);
//            BigDecimal tongSauGiam   = dieuTriRepo.sumSauGiam(id);
//
//            // ======= THU TIỀN =======
//            BigDecimal daThuHoanThanh = phieuThuRepo.sumDaThuHoanThanh(id);
//            long soPhieuThu           = phieuThuRepo.countByIdKhachHang(id);
//
//            BigDecimal daThuTienMat   = phieuThuRepo.sumDaThuTheoHinhThuc(id, "Tiền mặt");
//            BigDecimal daThuChuyenKhoan = phieuThuRepo.sumDaThuTheoHinhThuc(id, "Chuyển khoản");
//            BigDecimal daThuThe       = phieuThuRepo.sumDaThuTheoHinhThuc(id, "Thẻ");
//
//            // Công nợ
//            BigDecimal congNo = tongSauGiam.subtract(daThuHoanThanh != null ? daThuHoanThanh : BigDecimal.ZERO);
//
//            // Gần nhất
//            var phieuThuGanDay = phieuThuRepo.findTop5ByIdKhachHangOrderByNgayLapDesc(id);
//            var dieuTriGanNhat = dieuTriRepo.findByIdKhachHangOrderByNgayDieuTriDesc(id, PageRequest.of(0, 5));
//            long tongLanDieuTri = dieuTriRepo.countByIdKhachHang(id);
//
//            // Lịch hẹn
//            long lichHenSapToi = lichHenRepo.countByIdKhachHangAndThoiGianBatDauAfter(id, LocalDateTime.now());
//            var lichHenGanNhat = lichHenRepo.findByIdKhachHangOrderByThoiGianBatDauDesc(id, PageRequest.of(0, 5));
//
//            // add model
//            model.addAttribute("tongTruocGiam", tongTruocGiam);
//            model.addAttribute("tongGiamGia",   tongGiamGia);
//            model.addAttribute("tongThuSauGiam", tongSauGiam);
//
//            model.addAttribute("daThu", daThuHoanThanh);
//            model.addAttribute("congNo", congNo);
//            model.addAttribute("soPhieuThu", soPhieuThu);
//
//            model.addAttribute("daThuTienMat", daThuTienMat);
//            model.addAttribute("daThuChuyenKhoan", daThuChuyenKhoan);
//            model.addAttribute("daThuThe", daThuThe);
//
//            model.addAttribute("phieuThuGanDay", phieuThuGanDay);
//
//            model.addAttribute("lichHenSapToi", lichHenSapToi);
//            model.addAttribute("lichHenGanNhat", lichHenGanNhat);
//
//            model.addAttribute("tongLanDieuTri", tongLanDieuTri);
//            model.addAttribute("dieuTriGanNhat", dieuTriGanNhat);
//        }
//
//        return "customers/detail";
//    }
//}
