package com.empresa.springnomina.repository;

import com.empresa.springnomina.model.Empleados;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadosRepository extends JpaRepository<Empleados, String> {
}
