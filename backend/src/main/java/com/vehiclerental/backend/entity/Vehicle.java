package com.vehiclerental.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "vehiculo")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String marca;

    @Column(nullable = false, length = 50)
    private String modelo;

    @ManyToOne
    @JoinColumn(name = "id_categoria", nullable = false)
    private VehicleCategory categoria;

    public Vehicle() {}

    public Integer getId() {
        return id;
    }

    public VehicleCategory getCategoria() {
        return categoria;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setCategoria(VehicleCategory categoria) {
        this.categoria = categoria;
    }
}
