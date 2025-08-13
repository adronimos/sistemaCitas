package com.reinamadre.controller;

import com.reinamadre.model.TipoCita;
import com.reinamadre.service.TipoCitaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tipoCitas")
public class TipoCitaController {

    private final TipoCitaService service;

    public TipoCitaController(TipoCitaService service) {
        this.service = service;
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<TipoCita>> findAll() {
        List<TipoCita> response = this.service.findAll();
        if(response.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<TipoCita> create(@RequestBody TipoCita tipoCita) {
        try {
            TipoCita response = this.service.create(tipoCita);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear el tipo de cita: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<TipoCita> update(@RequestBody TipoCita tipoCita) {
        try {
            TipoCita response = this.service.update(tipoCita);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            System.out.println("Error al crear el tipo de cita: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }


}
