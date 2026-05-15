package com.mayhotel.web_khachsan_nhom2.controller;

import com.mayhotel.web_khachsan_nhom2.repository.LoaiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private LoaiRepository loaiRepository;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("loaiPhongs", loaiRepository.findAll());
        model.addAttribute("view", "view/Home/index");
        model.addAttribute("extra_css", "view/Home/index :: extra_css"); // Truyền đúng tên
        return "layout/layout";
    }
}