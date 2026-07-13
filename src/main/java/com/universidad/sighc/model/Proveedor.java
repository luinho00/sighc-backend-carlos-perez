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
@Table(name = "proveedores")
public class Proveedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long proveedorId;
    @NotBlank
    @Column(nullable = false, length = 120)
    private String razonSocial;
    @NotBlank
    @Column(nullable = false, unique = true, length = 20)
    private String identificacionFiscal;
    @Email
    @Column(length = 120)
    private String email;
    @Column(length = 30)
    private String telefono;
    @Column(length = 200)
    private String direccion;

    public Long getProveedorId() {
        return this.proveedorId;
    }

    public String getRazonSocial() {
        return this.razonSocial;
    }

    public String getIdentificacionFiscal() {
        return this.identificacionFiscal;
    }

    public String getEmail() {
        return this.email;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public void setProveedorId(final Long proveedorId) {
        this.proveedorId = proveedorId;
    }

    public void setRazonSocial(final String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public void setIdentificacionFiscal(final String identificacionFiscal) {
        this.identificacionFiscal = identificacionFiscal;
    }

    public void setEmail(final String email) {
        this.email = email;
    }

    public void setTelefono(final String telefono) {
        this.telefono = telefono;
    }

    public void setDireccion(final String direccion) {
        this.direccion = direccion;
    }

    public Proveedor() {
    }
}
