package com.example.session09_it210_bai3.controller;


import com.example.session09_it210_bai3.model.entity.ThemeDTO;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ThemeController {

    @GetMapping("/")
    public String homePage(
            @CookieValue(value = "theme_mode", required = false, defaultValue = "light") String themeMode,
            Model model
    ) {
        model.addAttribute("currentTheme", themeMode);
        model.addAttribute("themeDto", new ThemeDTO(themeMode));

        return "home-page";
    }

    @PostMapping("/change-theme")
    public String changeTheme(@ModelAttribute("themeDto") ThemeDTO themeDto, HttpServletResponse response) {
        Cookie cookie = new Cookie("theme_mode", themeDto.getMode());
        cookie.setMaxAge(30 * 24 * 60 * 60);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        response.addCookie(cookie);
        return "redirect:/";
    }
}