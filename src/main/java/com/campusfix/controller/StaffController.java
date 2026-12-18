package com.campusfix.controller;

import com.campusfix.service.CampusService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/staff")
public class StaffController {
    private final CampusService service;

    public StaffController(CampusService service) {
        this.service = service;
    }

    private Long userId(HttpSession session) {
        return (Long) session.getAttribute("userId");
    }

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("tickets", service.openTickets());
        return "staff/home";
    }

    @PostMapping("/resolve/{id}")
    public String resolve(@PathVariable Long id, HttpSession session, RedirectAttributes redirect) {
        if (id > 0 && service.resolve(id, userId(session)))
            redirect.addFlashAttribute("message", "Report marked as resolved.");
        else
            redirect.addFlashAttribute("error", "Report is missing or already resolved.");
        return "redirect:/staff/home";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        model.addAttribute("account", service.getAccount(userId(session)));
        model.addAttribute("resolvedCount", service.staffHistory(userId(session)).size());
        return "staff/profile";
    }

    @GetMapping("/history")
    public String history(HttpSession session, Model model) {
        model.addAttribute("tickets", service.staffHistory(userId(session)));
        return "staff/history";
    }
}
