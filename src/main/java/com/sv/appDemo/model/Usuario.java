package com.sv.appDemo.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Column(length = 100, nullable = false)
    private String email;

    @Column(length = 100, nullable = false)
    private String username;

    @Column(length = 100, nullable = false)
    private String password;

    @Column(length = 15)
    private String estatus;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "usuario_perfil",
        joinColumns = @JoinColumn(name = "usuario_id"),
        inverseJoinColumns = @JoinColumn(name = "perfil_id")
    )
    private List<Perfil> perfiles = new ArrayList<Perfil>();

    public Usuario() { }

    // método pedido por la guía: agregarPerfil() :contentReference[oaicite:3]{index=3}
    public void agregarPerfil(Perfil perfil) {
        if (perfil == null) return;

        // evitar duplicados (por id si ya existe)
        for (Perfil p : perfiles) {
            if (p.getId() != null && perfil.getId() != null && p.getId().equals(perfil.getId())) {
                return;
            }
            if (p.getNombre() != null && perfil.getNombre() != null && p.getNombre().equalsIgnoreCase(perfil.getNombre())) {
                return;
            }
        }
        perfiles.add(perfil);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEstatus() { return estatus; }
    public void setEstatus(String estatus) { this.estatus = estatus; }

    public List<Perfil> getPerfiles() { return perfiles; }
    public void setPerfiles(List<Perfil> perfiles) { this.perfiles = perfiles; }

    @Override
    public String toString() {
        return "Usuario [id=" + id + ", nombre=" + nombre + ", email=" + email
                + ", username=" + username + ", estatus=" + estatus
                + ", perfiles=" + perfiles + "]";
    }
}