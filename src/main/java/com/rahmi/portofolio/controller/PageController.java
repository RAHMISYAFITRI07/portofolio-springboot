package com.rahmi.portofolio.controller;

import com.rahmi.portofolio.model.ContactMessage;
import com.rahmi.portofolio.service.PortfolioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PageController {

    private final PortfolioService portfolioService;

    public PageController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping({"/", "/contact"})
    public String home(Model model) {
        model.addAttribute("profile", portfolioService.getProfile());
        model.addAttribute("skills", portfolioService.getSkills());
        model.addAttribute("projects", portfolioService.getProjects());
        if (!model.containsAttribute("contactMessage")) {
            model.addAttribute("contactMessage", new ContactMessage());
        }
        return "index";
    }

    @PostMapping("/contact")
    public String submitContact(@ModelAttribute("contactMessage") ContactMessage contactMessage,
                                RedirectAttributes redirectAttributes) {
        portfolioService.saveMessage(contactMessage);
        redirectAttributes.addFlashAttribute("successMessage",
                "Pesan berhasil dikirim. Terima kasih telah menghubungi RAHMI!");
        return "redirect:/#kontak";
    }

    @GetMapping("/messages")
    public String messages(Model model) {
        model.addAttribute("profile", portfolioService.getProfile());
        model.addAttribute("messages", portfolioService.getMessages());
        return "messages";
    }
}