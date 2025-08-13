package com.reinamadre.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.reinamadre.model.TipoCita;

import java.time.LocalDateTime;

public class AgregarCitaRequest {

    private String nombre_paciente;
    private String nombre_medico;
    private TipoCita tipoCita;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime fechaHoraInicio;

    public AgregarCitaRequest() {
    }

    public AgregarCitaRequest(String nombre_paciente, String nombre_medico, TipoCita tipoCita, LocalDateTime fechaHoraInicio) {
        this.nombre_paciente = nombre_paciente;
        this.nombre_medico = nombre_medico;
        this.tipoCita = tipoCita;
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public String getNombre_paciente() {
        return nombre_paciente;
    }

    public void setNombre_paciente(String nombre_paciente) {
        this.nombre_paciente = nombre_paciente;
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
