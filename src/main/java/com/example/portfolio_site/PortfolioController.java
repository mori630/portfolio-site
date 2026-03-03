package com.example.portfolio_site;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PortfolioController {

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("message","Welcome to my development journey!");
        return "index";
    }
}
