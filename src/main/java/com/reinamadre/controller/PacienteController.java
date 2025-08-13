package com.reinamadre.controller;

import com.reinamadre.model.Paciente;
import com.reinamadre.service.PacienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Paciente>> findAll() {
        List<Paciente> pacientes = service.findAll();
        if (!pacientes.isEmpty()) {
            return new ResponseEntity<>(pacientes, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<Paciente> create(@RequestBody Paciente paciente) {
        try {
            Paciente pacientePersistido = service.create(paciente);
            return new ResponseEntity<>(pacientePersistido, HttpStatus.CREATED);
        } catch (Exception e) {
            System.out.println("Error al crear el paciente: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<Paciente> update(@RequestBody Paciente paciente) {
        try {
            Paciente pacientePersistido = service.update(paciente);
            return new ResponseEntity<>(pacientePersistido, HttpStatus.CREATED);
        } catch (Exception e) {
            System.out.println("Error al actualizar el paciente: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
