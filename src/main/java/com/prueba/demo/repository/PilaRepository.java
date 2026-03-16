package com.prueba.demo.repository;

import com.prueba.demo.models.NodoPila;
import com.prueba.demo.models.Tarea;
import org.springframework.stereotype.Repository;

@Repository
public class PilaRepository {
    private NodoPila tope = null;

    public void push(Tarea nuevaTarea) {
        NodoPila nuevoNodo = new NodoPila(nuevaTarea);
        nuevoNodo.setSiguiente(tope);
        tope = nuevoNodo;
    }

    public Tarea pop() {
        if (tope == null) return null;
        Tarea tareaExtraida = tope.getTarea();
        tope = tope.getSiguiente();
        return tareaExtraida;
    }

    public Tarea peek() {
        if (tope == null) return null;
        return tope.getTarea();
    }
}