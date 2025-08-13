package com.reinamadre.controller;

import com.reinamadre.dto.MedicoRequest;
import com.reinamadre.model.Medico;
import com.reinamadre.service.MedicoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/medicos")
public class MedicoController {

    private final MedicoService service;

    public MedicoController(MedicoService service) {
        this.service = service;
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Medico>> findAll() {
        List<Medico> medicos = service.findAll();
        if (!medicos.isEmpty()) {
            return new ResponseEntity<>(medicos, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<Medico> create(@RequestBody MedicoRequest medico) {
        try {
            Medico medicoPersistido = service.create(medico);
            return new ResponseEntity<>(medicoPersistido, HttpStatus.CREATED);
        } catch (Exception e) {
            System.out.println("Error al crear el medico: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<Medico> update(@RequestBody Medico paciente) {
        try {
            Medico medicoPersistido = service.update(paciente);
            return new ResponseEntity<>(medicoPersistido, HttpStatus.CREATED);
        } catch (Exception e) {
            System.out.println("Error al actualizar el medico: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
