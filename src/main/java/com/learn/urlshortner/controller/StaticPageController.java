package com.learn.urlshortner.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StaticPageController {

    @GetMapping
    public String renderHomePage(Model model) {
        model.addAttribute("title", "Url Shortner - Thymeleaf");
        return "index";
    }

    @GetMapping("/about")
    public String renderDisplayPage() {
        return "about";
    }
}

