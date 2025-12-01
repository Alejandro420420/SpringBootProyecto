package com.empresa.springnomina.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "empleados")
@Data
public class Empleados {

    @Id
    private String dni;
    private String nombre;
    private String sexo;
    private int categoria;
    private int anyos;
}
