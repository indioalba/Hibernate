package org.example.data.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Direccion {
    private String calle;
    private String ciudad;
    @Column(name = "codigo_postal", length = 5)
    private String codigoPostal;
    // constructor vacío, getters y setters...
}
