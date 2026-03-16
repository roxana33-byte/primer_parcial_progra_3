package com.prueba.demo.controllers;

import com.prueba.demo.models.Tarea;
import com.prueba.demo.services.TareaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pila")
public class PilaController {
    private final TareaService service;

    public PilaController(TareaService service) {
        this.service = service;
    }

    @PostMapping("/push")
    public ResponseEntity<Tarea> agregar(@RequestBody Tarea t) {
        service.guardar(t);
        return new ResponseEntity<>(t, HttpStatus.CREATED);
    }

    @GetMapping("/peek")
    public ResponseEntity<Tarea> ver() {
        Tarea tarea = service.verUltima();
        if (tarea == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(tarea);
    }

    @DeleteMapping("/pop")
    public ResponseEntity<Tarea> sacar() {
        Tarea tarea = service.eliminar();
        if (tarea == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(tarea);
    }
}