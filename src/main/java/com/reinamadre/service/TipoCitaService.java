package com.reinamadre.service;

import com.reinamadre.model.TipoCita;
import com.reinamadre.repository.ITipoCitaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TipoCitaService {
    private final ITipoCitaRepository repository;

    public TipoCitaService(ITipoCitaRepository repository) {
        this.repository = repository;
    }

    public List<TipoCita> findAll() {
        return this.repository.findAll();
    }

    public TipoCita create(TipoCita tipoCita) {
        if(tipoCita.getNombre() == null || tipoCita.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre del tipo de cita no puede estar vacío");
        }
        return this.repository.save(tipoCita);
    }

    public TipoCita update(TipoCita tipoCita) throws Exception {
        if (this.repository.existsById(tipoCita.getId())) {
            return this.repository.save(tipoCita);
        }
        throw new Exception("No existe el tipo de cita");
    }

}
