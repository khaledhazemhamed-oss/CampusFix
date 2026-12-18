package com.campusfix.controller;

import com.campusfix.service.CampusService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/student")
public class StudentController {
    private final CampusService service;

    public StudentController(CampusService service) {
        this.service = service;
    }

    private Long userId(HttpSession session) {
        return (Long) session.getAttribute("userId");
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        model.addAttribute("tickets", service.studentOpen(userId(session)));
        return "student/home";
    }

    @PostMapping("/submit")
    public String submit(@RequestParam(defaultValue = "") String title,
                         @RequestParam(defaultValue = "") String location,
                         @RequestParam(defaultValue = "") String description,
                         HttpSession session, Model model, RedirectAttributes redirect) {
        String error = service.submit(userId(session), title.trim(), location.trim(), description.trim());
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("title", title);
            model.addAttribute("location", location);
            model.addAttribute("description", description);
            return home(session, model);
        }
        redirect.addFlashAttribute("message", "Report submitted.");
        return "redirect:/student/home";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        model.addAttribute("account", service.getAccount(userId(session)));
        model.addAttribute("reportCount", service.studentHistory(userId(session)).size());
        return "student/profile";
    }

    @GetMapping("/history")
    public String history(HttpSession session, Model model) {
        model.addAttribute("tickets", service.studentHistory(userId(session)));
        return "student/history";
    }
}
