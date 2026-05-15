package com.mayhotel.web_khachsan_nhom2.controller;

import com.mayhotel.web_khachsan_nhom2.model.PhieuDat;
import com.mayhotel.web_khachsan_nhom2.model.Phong;
import com.mayhotel.web_khachsan_nhom2.repository.PhieuDatRepository;
import com.mayhotel.web_khachsan_nhom2.repository.PhongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/booking") // Gộp chung tiền tố /booking cho gọn
public class BookingController {

    @Autowired
    private PhongRepository phongRepository;

    @Autowired
    private PhieuDatRepository phieuDatRepository;

    // 1. Trang điền thông tin đặt phòng
    @GetMapping("")
    public String showBookingPage(@RequestParam("room_id") Integer roomId,
                                  @RequestParam(value = "quantity", defaultValue = "1") Integer quantity,
                                  Model model) {
        Optional<Phong> phongOpt = phongRepository.findById(roomId);
        if (phongOpt.isPresent()) {
            Phong phong = phongOpt.get();
            BigDecimal totalPrice = phong.getPrice().multiply(new BigDecimal(quantity));

            model.addAttribute("phong", phong);
            model.addAttribute("quantity", quantity);
            model.addAttribute("totalPrice", totalPrice);

            return render(model, "booking");
        }
        return "redirect:/phong"; // Nếu không có phòng thì về trang danh sách
    }

    // 2. Xác nhận đặt phòng và lưu vào DB
    @PostMapping("/confirm")
    public String confirmBooking(@RequestParam("hoTen") String hoTen,
                                 @RequestParam("sdt") String sdt,
                                 @RequestParam("ngayCheckIn") String ngayCheckIn,
                                 @RequestParam("ngayCheckOut") String ngayCheckOut,
                                 @RequestParam("roomId") Integer roomId,
                                 @RequestParam("totalPrice") Double totalPrice) {

        PhieuDat phieu = new PhieuDat();
        phieu.setHoTen(hoTen);
        phieu.setSdt(sdt);
        phieu.setNgayCheckIn(LocalDate.parse(ngayCheckIn));
        phieu.setNgayCheckOut(LocalDate.parse(ngayCheckOut));
        phieu.setTotalPrice(totalPrice);

        phieuDatRepository.save(phieu);

        // Cập nhật trạng thái phòng sang "Đã đặt" (mã 2)
        phongRepository.findById(roomId).ifPresent(p -> {
            p.setMaTrangThai(2);
            phongRepository.save(p);
        });

        return "redirect:/booking/cart"; // Đặt xong nhảy về trang danh sách đã đặt
    }

    // 3. Xem danh sách phòng đã đặt thành công (Giỏ hàng)
    @GetMapping("/cart")
    public String showCart(Model model) {
        model.addAttribute("listHoaDon", phieuDatRepository.findAll());
        return render(model, "cart");
    }

    // Hàm render dùng chung để lồng vào layout.html
    private String render(Model model, String pageName) {
        // Trỏ đúng vào thư mục view/Booking/ như cây thư mục của bạn
        String viewPath = "view/Booking/" + pageName;
        model.addAttribute("view", viewPath);
        model.addAttribute("extra_css", viewPath + " :: extra_css");
        model.addAttribute("extra_js", viewPath + " :: extra_js");
        return "layout/layout";
    }
}