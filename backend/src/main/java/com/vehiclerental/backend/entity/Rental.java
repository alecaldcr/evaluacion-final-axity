package com.vehiclerental.backend.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "renta")
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Customer cliente;

    @ManyToOne
    @JoinColumn(name = "id_vehiculo", nullable = false)
    private Vehicle vehiculo;

    @ManyToOne
    @JoinColumn(name = "id_empleado", nullable = false)
    private Employee empleado;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_devolucion")
    private LocalDate fechaDevolucion;

    @Column(precision = 10, scale = 2)
    private BigDecimal tarifa;

    @Column(nullable = false, length = 10)
    private String estado;

    public Rental() {}

    public Integer getId() {
        return id;
    }

    public Customer getCliente() {
        return cliente;
    }

    public Vehicle getVehiculo() {
        return vehiculo;
    }

    public Employee getEmpleado() {
        return empleado;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public BigDecimal getTarifa() {
        return tarifa;
    }

    public String getEstado() {
        return estado;
    }

    public void setCliente(Customer cliente) {
        this.cliente = cliente;
    }

    public void setVehiculo(Vehicle vehiculo) {
        this.vehiculo = vehiculo;
    }

    public void setEmpleado(Employee empleado) {
        this.empleado = empleado;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public void setTarifa(BigDecimal tarifa) {
        this.tarifa = tarifa;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
