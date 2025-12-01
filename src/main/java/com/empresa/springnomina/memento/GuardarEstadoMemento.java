package com.empresa.springnomina.memento;

import org.springframework.stereotype.Component;

import java.util.Stack;

@Component
public class GuardarEstadoMemento {

    private final Stack<EmpleadosMemento> pila = new Stack<>();

    public void guardarEstado(EmpleadosMemento m) {
        pila.push(m);
    }

    public EmpleadosMemento recuperarUltimo() {
        return pila.isEmpty() ? null : pila.pop();
    }
}
