package com.empresa.springnomina.service;

import com.empresa.springnomina.model.Nominas;
import com.empresa.springnomina.repository.NominasRepository;
import org.springframework.stereotype.Service;

@Service
public class NominasService {

    private final NominasRepository repo;

    public NominasService(NominasRepository repo) {
        this.repo = repo;
    }

    public Nominas obtenerPorDni(String dni) {
        return repo.findByDni(dni);
    }

    public void guardar(Nominas n) {
        repo.save(n);
    }

    public void editar(Nominas n) {
        repo.save(n);
    }
}
