package com.reinamadre.controller;

import com.reinamadre.dto.ActualizarCitaRequest;
import com.reinamadre.dto.AgregarCitaRequest;
import com.reinamadre.model.Cita;
import com.reinamadre.service.CitaService;
import jakarta.websocket.server.PathParam;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/citas")
public class CitasController {

    private final CitaService service;

    public CitasController(CitaService service) {
        this.service = service;
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Cita>> findAll() {
        List<Cita> citas = service.findAll();
        if (citas.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>( citas,HttpStatus.OK);
    }

    @GetMapping("/findAllActive")
    public ResponseEntity<List<Cita>> findAllActive() {
        List<Cita> citas = service.findAllActive();
        if (citas.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>( citas,HttpStatus.OK);
    }

    @GetMapping("/findAllInActive")
    public ResponseEntity<List<Cita>> findAllInactive() {
        List<Cita> citas = service.findAllInactive();
        if (citas.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>( citas,HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody AgregarCitaRequest request) {
        try {
            Cita createdCita = this.service.agregar(request);
            return new ResponseEntity<>(createdCita, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear la cita: " + e.getMessage());
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody ActualizarCitaRequest request) {
        try {
            Cita createdCita = this.service.actualizar(request);
            return new ResponseEntity<>(createdCita, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear la cita: " + e.getMessage());
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/cancelar/{id}")
    public ResponseEntity<?> cancelar(@PathVariable Long id) {
        try {
            this.service.desactivarCita(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al cancelar la cita: " + e.getMessage());
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

}
