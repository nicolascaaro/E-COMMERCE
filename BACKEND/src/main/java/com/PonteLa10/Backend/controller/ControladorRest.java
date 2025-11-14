package com.PonteLa10.Backend.controller;

import com.PonteLa10.Backend.model.Persona;
import com.PonteLa10.Backend.repository.Repositorio;

import java.util.List;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/personas")
@CrossOrigin(origins = "http://localhost:4200")
public class ControladorRest {
    
    private final Repositorio repositorio;

    public ControladorRest(Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Persona> obtenerPersonas() {
        return repositorio.findAll();
    }

    @PostMapping
    public Persona crearPersona(@RequestBody Persona persona) {
        return repositorio.save(persona);
    }
}
