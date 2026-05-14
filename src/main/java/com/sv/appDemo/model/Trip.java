package com.sv.appDemo.model;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.*;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "trip")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 120, nullable = false)
    private String nombre;

    @Column(length = 255)
    private String descripcion;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    @Column(precision = 10, scale = 2)
    private BigDecimal costo;

    @JdbcTypeCode(SqlTypes.TINYINT)
    @Column(columnDefinition = "TINYINT")
    private Integer destacado;

    @JdbcTypeCode(SqlTypes.TINYINT)
    @Column(columnDefinition = "TINYINT")
    private Integer calificacion;

    @Column(length = 255)
    private String imagen;

    @Column(length = 15)
    private String estatus;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String detalles;

    @ManyToOne(optional = true)
    @JoinColumn(name = "id_categoria", nullable = true)
    private CategoriaTrip categoria;

    public Trip() { }

    @Override
    public String toString() {
        return "Trip [id=" + id
                + ", nombre=" + nombre
                + ", descripcion=" + descripcion
                + ", fecha=" + fecha
                + ", costo=" + costo
                + ", destacado=" + destacado
                + ", calificacion=" + calificacion
                + ", imagen=" + imagen
                + ", estatus=" + estatus
                + ", detalles=" + (detalles != null ? "[texto]" : "null")
                + ", categoria=" + categoria
                + "]";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public Integer getDestacado() {
        return destacado;
    }

    public void setDestacado(Integer destacado) {
        this.destacado = destacado;
    }

    public Integer getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Integer calificacion) {
        this.calificacion = calificacion;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public String getDetalles() {
        return detalles;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }

    public CategoriaTrip getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaTrip categoria) {
        this.categoria = categoria;
    }
}