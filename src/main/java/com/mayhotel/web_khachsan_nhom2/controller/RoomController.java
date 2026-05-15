package com.mayhotel.web_khachsan_nhom2.controller;

import com.mayhotel.web_khachsan_nhom2.repository.PhongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class RoomController {

    @Autowired
    private PhongRepository phongRepository;

    @GetMapping({"/rooms", "/rooms/all"})
    public String listRooms(Model model) {
        model.addAttribute("listPhong", phongRepository.findAll());
        model.addAttribute("view", "view/Rooms/list");

        // THÊM DÒNG NÀY: Truyền địa chỉ fragment CSS của trang danh sách phòng
        model.addAttribute("extra_css", "view/Rooms/list :: extra_css");

        return "layout/layout";
    }

    @GetMapping("/rooms/{id}")
    public String roomDetail(@PathVariable("id") Integer id, Model model) {
        // Tìm phòng theo ID
        java.util.Optional<com.mayhotel.web_khachsan_nhom2.model.Phong> phongOpt = phongRepository.findById(id);

        if (phongOpt.isPresent()) {
            model.addAttribute("phong", phongOpt.get());
            model.addAttribute("view", "view/Rooms/detail"); // Trỏ tới file detail.html
            return "layout/layout";
        } else {
            // Nếu không tìm thấy phòng (ví dụ khách gõ ID bậy bạ), đẩy về trang danh sách
            return "redirect:/rooms";
        }
    }
}