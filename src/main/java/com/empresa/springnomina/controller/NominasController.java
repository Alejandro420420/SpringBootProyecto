package com.empresa.springnomina.controller;

import com.empresa.springnomina.model.Nominas;
import com.empresa.springnomina.service.NominasService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/nominas")
public class NominasController {

    private final NominasService service;

    public NominasController(NominasService s) {
        this.service = s;
    }

    @PostMapping("/consultar")
    public String consultar(@RequestParam String dni, Model model) {

        Nominas n = service.obtenerPorDni(dni);

        if (n == null) {
            model.addAttribute("error", "No hay nómina para el DNI: " + dni);
        } else {
            model.addAttribute("nomina", n);
        }
        return "salario";
    }
}
