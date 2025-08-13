package com.reinamadre.dto;

public class UsuarioResponse {
    private Long id;
    private String correo;
    private String cuenta;
    private boolean activo;

    public UsuarioResponse() {
    }

    public UsuarioResponse(Long id, String correo, String cuenta, boolean activo) {
        this.activo = activo;
        this.cuenta = cuenta;
        this.correo = correo;
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
