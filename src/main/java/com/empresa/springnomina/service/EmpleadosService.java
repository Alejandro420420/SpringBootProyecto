package com.empresa.springnomina.service;

import com.empresa.springnomina.model.Empleados;
import com.empresa.springnomina.repository.EmpleadosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadosService {

    private final EmpleadosRepository repo;

    public EmpleadosService(EmpleadosRepository repo) {
        this.repo = repo;
    }

    public List<Empleados> listar() {
        return repo.findAll();
    }

    public Empleados obtener(String dni) {
        return repo.findById(dni).orElse(null);
    }

    public void guardar(Empleados e) {
        repo.save(e);
    }

    public void borrar(String dni) {
        repo.deleteById(dni);
    }
}
