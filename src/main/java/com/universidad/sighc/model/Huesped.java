package com.universidad.sighc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "huespedes")
public class Huesped {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long huespedId;
    @NotBlank
    @Column(nullable = false, length = 80)
    private String nombre;
    @NotBlank
    @Column(nullable = false, length = 80)
    private String apellido;
    @NotBlank
    @Column(nullable = false, unique = true, length = 30)
    private String documento;
    @Email
    @Column(length = 120)
    private String email;
    @Column(length = 30)
    private String telefono;
    @Column(length = 250)
    private String preferencias;

    public Long getHuespedId() {
        return this.huespedId;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    public String getDocumento() {
        return this.documento;
    }

    public String getEmail() {
        return this.email;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public String getPreferencias() {
        return this.preferencias;
    }

    public void setHuespedId(final Long huespedId) {
        this.huespedId = huespedId;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(final String apellido) {
        this.apellido = apellido;
    }

    public void setDocumento(final String documento) {
        this.documento = documento;
    }

    public void setEmail(final String email) {
        this.email = email;
    }

    public void setTelefono(final String telefono) {
        this.telefono = telefono;
    }

    public void setPreferencias(final String preferencias) {
        this.preferencias = preferencias;
    }

    public Huesped() {
    }
}
