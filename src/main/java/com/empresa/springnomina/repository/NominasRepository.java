package com.empresa.springnomina.repository;

import com.empresa.springnomina.model.Nominas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NominasRepository extends JpaRepository<Nominas, Integer> {
    Nominas findByDni(String dni);
}
