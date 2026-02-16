package com.reservation.sallefete.controller;

import com.reservation.sallefete.service.SalleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final SalleService salleService;

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("salles", salleService.findDisponibles());
        return "index";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "error/access-denied";
    }
}