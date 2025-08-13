package com.reinamadre.service;

import com.reinamadre.model.Paciente;
import com.reinamadre.repository.IPacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    private final IPacienteRepository repository;

    public PacienteService(IPacienteRepository repository) {
        this.repository = repository;
    }


    public List<Paciente> findAll() {
        return this.repository.findAll();
    }

    @Transactional
    public Paciente create(Paciente paciente) throws Exception {
        if (paciente == null || paciente.getNombre() == null) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        return this.repository.save(paciente);
    }

    @Transactional
    public Paciente update(Paciente paciente) throws Exception {
        if (paciente == null || paciente.getId() == null || paciente.getNombre() == null) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        return this.repository.save(paciente);
    }

    @Transactional
    public Paciente consultarOCrear(String nombre){
        Optional<Paciente> pacienteExiste = this.repository.findByNombre(nombre);
        if (pacienteExiste.isPresent()) {
            return pacienteExiste.get();
        } else {
            Paciente nuevoPaciente = new Paciente();
            nuevoPaciente.setNombre(nombre);
            return this.repository.save(nuevoPaciente);
        }
    }

}
