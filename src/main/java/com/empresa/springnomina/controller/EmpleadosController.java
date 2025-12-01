package com.empresa.springnomina.controller;

import com.empresa.springnomina.memento.EmpleadosMemento;
import com.empresa.springnomina.memento.GuardarEstadoMemento;
import com.empresa.springnomina.model.Empleados;
import com.empresa.springnomina.model.Nominas;
import com.empresa.springnomina.service.EmpleadosService;
import com.empresa.springnomina.service.NominasService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.stream.IntStream;
import java.util.List;

@Controller
@RequestMapping("/empleados")
public class EmpleadosController {

    private final EmpleadosService empleadosService;
    private final NominasService nominasService;
    private final GuardarEstadoMemento gestor;

    public EmpleadosController(
            EmpleadosService es,
            NominasService ns,
            GuardarEstadoMemento gm) {

        this.empleadosService = es;
        this.nominasService = ns;
        this.gestor = gm;
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("lista", empleadosService.listar());
        return "listar";
    }

    @GetMapping("/crear")
    public String crear(Model model) {
        List<Integer> categorias = IntStream.rangeClosed(1, 10)
                .map(i -> 5000 + (i - 1) * 2000)
                .boxed()
                .toList();

        model.addAttribute("categorias", categorias);
        return "crear";
    }

    @PostMapping("/guardar")
    public String guardar(Empleados e) {

        empleadosService.guardar(e);

        double sueldoBase = e.getCategoria();
        double sueldo = (e.getCategoria() + 5000) * e.getAnyos();

        Nominas n = new Nominas();
        n.setDni(e.getDni());
        n.setSueldoBase(sueldoBase);
        n.setSueldo(sueldo);

        nominasService.guardar(n);

        return "redirect:/empleados/lista";
    }
}
