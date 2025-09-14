package com.example.demo28;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index"; // index.html din templates
    }

    @GetMapping("/message")
    @ResponseBody
    public String getMessage() {
        return "Bun venit!";
    }

}