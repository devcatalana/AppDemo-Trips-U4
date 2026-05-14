package com.sv.appDemo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.sv.appDemo.model.Perfil;
import com.sv.appDemo.model.Usuario;
import com.sv.appDemo.repository.IPerfilRepository;
import com.sv.appDemo.repository.IUsuarioRepository;

@Component
public class RelacionesU3Runner implements CommandLineRunner {

    @Autowired
    private IPerfilRepository repoPerfil;

    @Autowired
    private IUsuarioRepository repoUsuario;

    @Override
    public void run(String... args) throws Exception {
        crearPerfiles();
        crearUsuarioConDosPerfiles();
        getUsuario();
    }

    // 1) lista de perfiles (guía) :contentReference[oaicite:5]{index=5}
    private List<Perfil> getListaPerfiles() {
        List<Perfil> lista = new ArrayList<Perfil>();
        lista.add(new Perfil(null, "ADMIN"));
        lista.add(new Perfil(null, "USUARIO"));
        lista.add(new Perfil(null, "SUPERADMIN"));
        return lista;
    }

    // 2) insertar perfiles (guía) :contentReference[oaicite:6]{index=6}
    private void crearPerfiles() {
        if (repoPerfil.count() > 0) return;
        repoPerfil.saveAll(getListaPerfiles());
        System.out.println("Perfiles creados.");
    }

    // 3) crear usuario con 2 perfiles (guía) :contentReference[oaicite:7]{index=7}
    private void crearUsuarioConDosPerfiles() {
        if (repoUsuario.count() > 0) return;

        Perfil admin = repoPerfil.findByNombre("ADMIN");
        Perfil usuario = repoPerfil.findByNombre("USUARIO");

        Usuario u = new Usuario();
        u.setNombre("Alejandro");
        u.setEmail("alejandro@mail.com");
        u.setUsername("alejandro");
        u.setPassword("123");
        u.setEstatus("ACTIVO");

        u.agregarPerfil(admin);
        u.agregarPerfil(usuario);

        repoUsuario.save(u);
        System.out.println("Usuario creado con 2 perfiles.");
    }

    // 4) buscar usuario y mostrar perfiles (guía) :contentReference[oaicite:8]{index=8}
    private void getUsuario() {
        Usuario u = repoUsuario.findByUsername("alejandro");
        if (u == null) {
            System.out.println("No se encontró el usuario alejandro.");
            return;
        }

        System.out.println("Usuario: " + u.getUsername());
        System.out.println("Perfiles:");
        for (Perfil p : u.getPerfiles()) {
            System.out.println(" - " + p.getNombre());
        }
    }
}