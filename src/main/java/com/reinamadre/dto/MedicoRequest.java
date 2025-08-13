package com.reinamadre.dto;

public class MedicoRequest {

    private String nombre;

    public MedicoRequest() {
    }

    public MedicoRequest(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
