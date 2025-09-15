package com.example.datn_v2.controller;

import com.example.datn_v2.entity.ChiTietDieuTri;
import com.example.datn_v2.entity.PhieuChi;
import com.example.datn_v2.entity.PhieuThu;
import com.example.datn_v2.entity.ThanhToanDieuTri;
import com.example.datn_v2.entity.id.ThanhToanDieuTriId;
import com.example.datn_v2.repository.ChiTietDieuTriRepository;
import com.example.datn_v2.repository.KhachHangRepository;
import com.example.datn_v2.repository.NhanSuRepository;
import com.example.datn_v2.repository.PhieuChiRepository;
import com.example.datn_v2.repository.PhieuThuRepository;
import com.example.datn_v2.repository.ThanhToanDieuTriRepository;
import com.example.datn_v2.service.PaymentsService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
// Map đồng thời /payments và /thanh-toan
@RequestMapping({"/payments", "/thanh-toan"})
public class PaymentsController {

    private final PaymentsService svc;
    private final KhachHangRepository khRepo;
    private final NhanSuRepository nsRepo;
    private final PhieuThuRepository phieuThuRepo;
    private final PhieuChiRepository phieuChiRepository;
    private final ChiTietDieuTriRepository dieuTriRepo;
    private final ThanhToanDieuTriRepository phanBoRepo;

    // ====== PAGE ======
    @GetMapping
    public String index() { return "payments/index"; }

    // ====== TABLE FRAGMENTS ======
    @GetMapping("/frag/phieu-thu")
    public String fragPhieuThu(Model model){
        model.addAttribute("rows", svc.listPhieuThu());
        return "payments/fragments :: phieuThuTable";
    }

    @GetMapping("/frag/phieu-chi")
    public String fragPhieuChi(Model model){
        model.addAttribute("rows", svc.listPhieuChi());
        return "payments/fragments :: phieuChiTable";
    }

    @GetMapping("/frag/phan-bo")
    public String fragPhanBo(Model model){
        model.addAttribute("rows", svc.listPhanBo());
        return "payments/fragments :: phanBoTable";
    }

    // ====== MODAL FORMS ======
    @GetMapping("/modal/phieu-thu/new")
    public String modalPtNew(Model model){
        model.addAttribute("pt", new PhieuThu());
        model.addAttribute("khachHangs", khRepo.findAll());
        model.addAttribute("nhanSus", nsRepo.findByActiveTrueOrderByHoTenAsc());
        return "payments/fragments :: phieuThuForm";
    }

    @GetMapping("/modal/phieu-thu/{id}/edit")
    public String modalPtEdit(@PathVariable Integer id, Model model){
        model.addAttribute("pt", phieuThuRepo.findById(id).orElseThrow());
        model.addAttribute("khachHangs", khRepo.findAll());
        model.addAttribute("nhanSus", nsRepo.findByActiveTrueOrderByHoTenAsc());
        return "payments/fragments :: phieuThuForm";
    }

    @GetMapping("/modal/phieu-chi/new")
    public String modalPcNew(Model model){
        model.addAttribute("pc", new PhieuChi());
        model.addAttribute("nhanSus", nsRepo.findByActiveTrueOrderByHoTenAsc());
        return "payments/fragments :: phieuChiForm";
    }

    @GetMapping("/modal/phieu-chi/{id}/edit")
    public String modalPcEdit(@PathVariable Integer id, Model model){
        model.addAttribute("pc", phieuChiRepository.findById(id).orElseThrow());
        model.addAttribute("nhanSus", nsRepo.findByActiveTrueOrderByHoTenAsc());
        return "payments/fragments :: phieuChiForm";
    }

    @GetMapping("/modal/phan-bo/new")
    public String modalPbNew(Model model){
        model.addAttribute("ptList", phieuThuRepo.findAll());
        model.addAttribute("dtList", dieuTriRepo.findAll());
        model.addAttribute("pb", new ThanhToanDieuTri());
        return "payments/fragments :: phanBoForm";
    }

    // (BỔ SUNG) Mở form SỬA phân bổ
    @GetMapping("/modal/phan-bo/{idPhieuThu}/{idDieuTri}/edit")
    public String modalPbEdit(@PathVariable Integer idPhieuThu,
                              @PathVariable Integer idDieuTri,
                              Model model){
        var id = new ThanhToanDieuTriId(idPhieuThu, idDieuTri);
        var pb = phanBoRepo.findById(id).orElseThrow();
        model.addAttribute("ptList", phieuThuRepo.findAll());
        model.addAttribute("dtList", dieuTriRepo.findAll());
        model.addAttribute("pb", pb);
        return "payments/fragments :: phanBoForm";
    }

    // ====== ACTIONS (HTMX) ======
    @PostMapping("/act/phieu-thu")
    public String actPt(@ModelAttribute PhieuThu pt, Model model, HttpServletResponse resp){
        if (pt.getIdPhieuThu() == null) svc.createPhieuThu(pt);
        else svc.updatePhieuThu(pt.getIdPhieuThu(), pt);
        resp.setHeader("HX-Trigger","{\"paymentsUpdated\":true,\"hideModal\":true,\"X-Toast\":\"Đã lưu phiếu thu\"}");
        model.addAttribute("rows", svc.listPhieuThu());
        return "payments/fragments :: phieuThuTable";
    }

    @DeleteMapping("/act/phieu-thu/{id}")
    public String delPt(@PathVariable Integer id, Model model){
        svc.deletePhieuThu(id);
        model.addAttribute("rows", svc.listPhieuThu());
        return "payments/fragments :: phieuThuTable";
    }

    @PostMapping("/act/phieu-chi")
    public String actPc(@ModelAttribute PhieuChi pc, Model model, HttpServletResponse resp){
        if (pc.getIdPhieuChi() == null) svc.createPhieuChi(pc);
        else svc.updatePhieuChi(pc.getIdPhieuChi(), pc);
        resp.setHeader("HX-Trigger","{\"paymentsUpdated\":true,\"hideModal\":true,\"X-Toast\":\"Đã lưu phiếu chi\"}");
        model.addAttribute("rows", svc.listPhieuChi());
        return "payments/fragments :: phieuChiTable";
    }

    @DeleteMapping("/act/phieu-chi/{id}")
    public String delPc(@PathVariable Integer id, Model model){
        svc.deletePhieuChi(id);
        model.addAttribute("rows", svc.listPhieuChi());
        return "payments/fragments :: phieuChiTable";
    }

    @PostMapping("/act/phan-bo")
    public String actPb(@RequestParam Integer idPhieuThu,
                        @RequestParam Integer idDieuTri,
                        @RequestParam java.math.BigDecimal soTienPhanBo,
                        Model model, HttpServletResponse resp){
        var pb = new ThanhToanDieuTri();
        pb.setId(new ThanhToanDieuTriId(idPhieuThu, idDieuTri));
        pb.setPhieuThu(phieuThuRepo.findById(idPhieuThu).orElseThrow());
        pb.setDieuTri(dieuTriRepo.findById(idDieuTri).orElseThrow());
        pb.setSoTienPhanBo(soTienPhanBo);
        svc.upsertPhanBo(pb);

        resp.setHeader("HX-Trigger","{\"paymentsUpdated\":true,\"hideModal\":true,\"X-Toast\":\"Đã lưu phân bổ\"}");
        model.addAttribute("rows", svc.listPhanBo());
        return "payments/fragments :: phanBoTable";
    }

    @DeleteMapping("/act/phan-bo/{idPhieuThu}/{idDieuTri}")
    public String delPb(@PathVariable Integer idPhieuThu,
                        @PathVariable Integer idDieuTri,
                        Model model){
        svc.deletePhanBo(new ThanhToanDieuTriId(idPhieuThu, idDieuTri));
        model.addAttribute("rows", svc.listPhanBo());
        return "payments/fragments :: phanBoTable";
    }
}
