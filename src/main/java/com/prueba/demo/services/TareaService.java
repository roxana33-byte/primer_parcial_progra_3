package com.prueba.demo.services;

import com.prueba.demo.models.Tarea;
import com.prueba.demo.repository.PilaRepository;
import org.springframework.stereotype.Service;

@Service
public class TareaService {
    private final PilaRepository repository;

    public TareaService(PilaRepository repository) {
        this.repository = repository;
    }

    public void guardar(Tarea t) { repository.push(t); }
    public Tarea eliminar() { return repository.pop(); }
    public Tarea verUltima() { return repository.peek(); }
}