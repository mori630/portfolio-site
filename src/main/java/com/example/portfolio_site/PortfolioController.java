package com.example.portfolio_site;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class PortfolioController {

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("message","Welcome to my development journey!");

        List<String> slills = List.of("Java", "Spring Boot", "Git/GitHub", "JavaScript", "SQL");

        model.addAttribute("skillList", slills);

        return "index";
    }
}
