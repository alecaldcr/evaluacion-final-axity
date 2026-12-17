package com.vehiclerental.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "categoria_vehiculo")
public class VehicleCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 30)
    private String nombre;

    public VehicleCategory() {}

    public Integer getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
