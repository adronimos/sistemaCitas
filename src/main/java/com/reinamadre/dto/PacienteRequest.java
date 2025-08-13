package com.reinamadre.dto;

public class PacienteRequest {

    private String nombre;

    public PacienteRequest() {
    }

    public PacienteRequest(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
