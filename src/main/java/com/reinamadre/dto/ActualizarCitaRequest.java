package com.reinamadre.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.reinamadre.model.Paciente;
import com.reinamadre.model.TipoCita;

import java.time.LocalDateTime;

public class ActualizarCitaRequest {

    private Long id;
    private String numeroCita;
    private Paciente paciente;
    private String nombre_medico;
    private TipoCita tipoCita;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime fechaHoraInicio;

    public ActualizarCitaRequest() {
    }

    public ActualizarCitaRequest(Long id, String numeroCita, Paciente paciente, String nombre_medico, TipoCita tipoCita, LocalDateTime fechaHoraInicio) {
        this.id = id;
        this.numeroCita = numeroCita;
        this.paciente = paciente;
        this.nombre_medico = nombre_medico;
        this.tipoCita = tipoCita;
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public String getNumeroCita() {
        return numeroCita;
    }

    public void setNumeroCita(String numeroCita) {
        this.numeroCita = numeroCita;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre_medico() {
        return nombre_medico;
    }

    public void setNombre_medico(String nombre_medico) {
        this.nombre_medico = nombre_medico;
    }

    public TipoCita getTipoCita() {
        return tipoCita;
    }

    public void setTipoCita(TipoCita tipoCita) {
        this.tipoCita = tipoCita;
    }

    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }
}
