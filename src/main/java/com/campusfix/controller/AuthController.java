package com.campusfix.controller;

import com.campusfix.model.Account;
import com.campusfix.service.CampusService;
import jakarta.servlet.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Locale;

@Controller
public class AuthController {
    private final CampusService service;

    public AuthController(CampusService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(HttpSession session) {
        String role = (String) session.getAttribute("role");
        if ("STUDENT".equals(role)) return "redirect:/student/home";
        if ("STAFF".equals(role)) return "redirect:/staff/home";
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam(defaultValue = "") String name,
                           @RequestParam(defaultValue = "") String username,
                           @RequestParam(defaultValue = "") String password,
                           Model model, RedirectAttributes redirect) {
        username = username.trim().toLowerCase(Locale.ROOT);
        String error = service.register(name.trim(), username, password);
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("name", name);
            model.addAttribute("username", username);
            return "register";
        }
        redirect.addFlashAttribute("message", "Account created. Please log in.");
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage(@CookieValue(value = "campusfix_username", defaultValue = "")
                            String username, HttpSession session, Model model) {
        if (session.getAttribute("role") != null) return "redirect:/";
        if (service.validUsername(username)) {
            model.addAttribute("username", username);
            model.addAttribute("remember", true);
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam(defaultValue = "") String username,
                        @RequestParam(defaultValue = "") String password,
                        @RequestParam(defaultValue = "false") boolean remember,
                        HttpServletRequest request, HttpServletResponse response, Model model) {
        username = username.trim().toLowerCase(Locale.ROOT);
        Account account = service.login(username, password);
        if (account == null) {
            model.addAttribute("error", "Invalid username or password.");
            model.addAttribute("username", username);
            model.addAttribute("remember", remember);
            return "login";
        }

        HttpSession session = request.getSession();
        request.changeSessionId();
        session.setAttribute("userId", account.getId());
        session.setAttribute("role", account.getRole());
        session.setAttribute("fullName", account.getFullName());

        Cookie cookie = new Cookie("campusfix_username", remember ? username : "");
        cookie.setPath("/");
        cookie.setMaxAge(remember ? 7 * 24 * 60 * 60 : 0);
        cookie.setHttpOnly(true);
        cookie.setAttribute("SameSite", "Lax");
        response.addCookie(cookie);
        return "redirect:/";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
