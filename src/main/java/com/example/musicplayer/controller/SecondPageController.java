package com.example.musicplayer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SecondPageController {

    @GetMapping("/second-page")
    public String secondPage() {
        return "second-page";
    }
}
