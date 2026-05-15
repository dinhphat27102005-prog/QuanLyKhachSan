package com.mayhotel.web_khachsan_nhom2.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/account")
public class AccountController {

    @GetMapping("/profile")
    public String showProfile(HttpSession session, Model model) {
        // Lấy đối tượng user từ session (đã lưu khi đăng nhập)
        Object user = session.getAttribute("user");

        if (user == null) {
            // Nếu chưa đăng nhập thì đẩy về trang login
            return "redirect:/account/login";
        }

        // Gửi dữ liệu user sang view
        model.addAttribute("u", user);

        return render(model, "profile");
    }

    private String render(Model model, String pageName) {
        // Trỏ vào thư mục view/Account/ như trong cây thư mục của bạn
        String viewPath = "view/Account/" + pageName;

        model.addAttribute("view", viewPath);
        model.addAttribute("extra_css", viewPath + " :: extra_css");
        model.addAttribute("extra_js", viewPath + " :: extra_js");

        return "layout/layout";
    }
}