package com.example.it210_session09_bai03.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    private static final String COOKIE_NAME = "theme";
    private static final int MAX_AGE_SECONDS = 30 * 24 * 60 * 60;

    @GetMapping("/")
    public String homePage(
            @CookieValue(value = COOKIE_NAME, defaultValue = "light") String theme,
            Model model) {
        model.addAttribute("theme", theme);
        return "home";
    }

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {
        Cookie cookie = new Cookie(COOKIE_NAME, theme);
        cookie.setMaxAge(MAX_AGE_SECONDS);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        response.addCookie(cookie);
        return "redirect:/";
    }
}
