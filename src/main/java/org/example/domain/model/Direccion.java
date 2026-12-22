package org.example.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Direccion {
    private String calle;
    private String ciudad;
    @Column(name = "codigo_postal", length = 5)
    private String codigoPostal;

    protected Direccion(){}

    public Direccion(String calle, String ciudad, String codigoPostal) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
    }
}
