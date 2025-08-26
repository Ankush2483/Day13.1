package com.rendering.thymeleafEx.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class myController {
    @GetMapping("/about")
    public String about(){
        return"about";
    }
}
