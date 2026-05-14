package com.sv.appDemo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categoria")
public class CategoriaTrip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 80, nullable = false)
    private String nombre;

    @Column(length = 255)
    private String descripcion;

    public CategoriaTrip() { }

    public CategoriaTrip(Integer id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() {
        return "CategoriaTrip [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + "]";
    }
}