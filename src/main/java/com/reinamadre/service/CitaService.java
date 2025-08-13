package com.reinamadre.service;

import com.reinamadre.dto.ActualizarCitaRequest;
import com.reinamadre.dto.AgregarCitaRequest;
import com.reinamadre.model.Cita;
import com.reinamadre.model.Medico;
import com.reinamadre.model.Paciente;
import com.reinamadre.repository.ICitaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class CitaService {

    private final ICitaRepository repository;
    private final PacienteService pacienteService;
    private final MedicoService medicoService;

    public CitaService(ICitaRepository repository, PacienteService pacienteService, MedicoService medicoService) {
        this.repository = repository;
        this.pacienteService = pacienteService;
        this.medicoService = medicoService;
    }

    public List<Cita> findAll() {
        return this.repository.findAll();
    }
    public List<Cita> findAllActive() {
        return this.repository.findAllActive();
    }
    public List<Cita> findAllInactive() {
        return this.repository.findAllInActive();
    }

    public boolean desactivarCita(Long id) {
        Cita citaActual = this.repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Cita no encontrada"));
        citaActual.setStatus(false);
        this.repository.save(citaActual);
        return true;
    }

    public Cita agregar(AgregarCitaRequest request) {
        if ( request.getNombre_medico() == null
                || request.getFechaHoraInicio() == null
                || request.getNombre_paciente() == null
                || request.getTipoCita() == null
        ) {
            throw new IllegalArgumentException("Nombre del médico, fechas, paciente y tipo de cita son obligatorios");
        }

        Paciente paciente = this.pacienteService.consultarOCrear(request.getNombre_paciente());
        Medico medico = this.medicoService.consultarOCrear(request.getNombre_medico());
        LocalDateTime fechaHoraFin = request.getFechaHoraInicio().plusMinutes(30);

        if ( this.repository.validarTraslape(medico.getId(), request.getFechaHoraInicio(), fechaHoraFin).isPresent() ) {
            throw new IllegalArgumentException("Existe un traslape en el horario y medico indicado");
        }

        Cita cita = new Cita(
                request.getFechaHoraInicio(),
                fechaHoraFin,
                paciente,
                medico,
                request.getTipoCita()
        );
        return this.repository.save(cita);
    }

    public Cita actualizar(ActualizarCitaRequest request) {
        if ( request.getId() == null
                || request.getNumeroCita() == null
                ||request.getNombre_medico() == null
                || request.getFechaHoraInicio() == null
                || request.getTipoCita() == null
        ) {
            throw new IllegalArgumentException("Faltan campos obligatorios");
        }
        Cita citaActual = this.repository.findById(request.getId()).orElseThrow(() -> new IllegalArgumentException("Cita no encontrada"));
        Medico medico = this.medicoService.consultarOCrear(request.getNombre_medico());
        LocalDateTime fechaHoraFin = request.getFechaHoraInicio().plusMinutes(30);

        Optional<Cita> existente = this.repository.validarTraslape(medico.getId(), request.getFechaHoraInicio(), fechaHoraFin);

        if (existente.isPresent()  && !Objects.equals(existente.get().getId(), citaActual.getId())) {
            throw new IllegalArgumentException("Ya existe una cita con el mismo médico en el mismo horario");
        }

        citaActual.setFechaHoraInicio(request.getFechaHoraInicio());
        citaActual.setFechaHoraFin(fechaHoraFin);
        citaActual.setMedico(medico);
        citaActual.setTipoCita(request.getTipoCita());
        return this.repository.save(citaActual);
    }

}
