package com.reinamadre.service;

import com.reinamadre.dto.MedicoRequest;
import com.reinamadre.model.Medico;
import com.reinamadre.repository.IMedicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoService {

    private final IMedicoRepository repository;

    public MedicoService(
        IMedicoRepository repository
    ) {
        this.repository = repository;
    }

    public List<Medico> findAll() {
        return this.repository.findAll();
    }

    @Transactional
    public Medico create(MedicoRequest medico) throws Exception {
        if(medico == null || medico.getNombre() == null) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        return this.repository.save(new Medico(
                medico.getNombre()
        ));
    }

    @Transactional
    public Medico update(Medico medico) throws Exception {
        if(medico == null || medico.getId() == null || medico.getNombre() == null) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        return this.repository.save(medico);
    }

    @Transactional
    public Medico consultarOCrear(String nombre){
        Optional<Medico> medicoExiste = this.repository.findByNombre(nombre);
        if (medicoExiste.isPresent()) {
            return medicoExiste.get();
        } else {
            Medico nuevoMedico = new Medico();
            nuevoMedico.setNombre(nombre);
            return this.repository.save(nuevoMedico);
        }
    }


}
