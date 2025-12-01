package com.empresa.springnomina.memento;

import com.empresa.springnomina.model.Empleados;

public class EmpleadosMemento {

    private final String dni;
    private final String nombre;
    private final String sexo;
    private final int categoria;
    private final int anyos;

    public EmpleadosMemento(Empleados e) {
        this.dni = e.getDni();
        this.nombre = e.getNombre();
        this.sexo = e.getSexo();
        this.categoria = e.getCategoria();
        this.anyos = e.getAnyos();
    }

    public void restaurar(Empleados e) {
        e.setNombre(nombre);
        e.setSexo(sexo);
        e.setCategoria(categoria);
        e.setAnyos(anyos);
    }

    public String getDni() { return dni; }
}
