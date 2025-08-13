package com.reinamadre.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String correo;

    @Column()
    private String cuenta;

    @Column(nullable = false)
    private String clave_acceso;

    @Column(nullable = false)
    private boolean activo = true;

    @PostPersist
    public void serialCuenta() {
        if (this.cuenta == null) {
            this.cuenta = "U-" + String.format("%05d", this.id);
        }
    }

    public Usuario() {}

    public Usuario(String correo, String clave_acceso) {
        this.correo = correo;
        this.clave_acceso = clave_acceso;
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

    public String getClave_acceso() {
        return clave_acceso;
    }

    public void setClave_acceso(String clave_acceso) {
        this.clave_acceso = clave_acceso;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }
}
