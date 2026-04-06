package com.sena.datapixel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class viewController {

    @GetMapping("/")
    public String index() {
        return "index"; // Abre templates/index.html
    }

    @GetMapping("/registro")
    public String registro() {
        return "registro"; // Abre templates/registro.html
    }

    @GetMapping("/recuperar")
    public String recuperar() {
        return "recuperar"; // Abre templates/recuperar.html
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard"; // Abre templates/dashboard.html
    }
}