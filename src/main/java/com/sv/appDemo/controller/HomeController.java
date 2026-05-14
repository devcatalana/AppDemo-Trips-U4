package com.sv.appDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.sv.appDemo.service.ITripService;

@Controller
public class HomeController {

    private final ITripService tripService;

    @Autowired
    public HomeController(ITripService tripService) {
        this.tripService = tripService;
    }

    @GetMapping("/")
    public String mostrarHome(Model model) {
        model.addAttribute("trips", tripService.buscarTodos());
        return "home";
    }

    @GetMapping("/tabla")
    public String mostrarTabla(Model model) {
        model.addAttribute("trips", tripService.buscarTodos());
        return "tabla";
    }
}