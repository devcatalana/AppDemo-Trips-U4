package com.sv.appDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sv.appDemo.model.Perfil;

public interface IPerfilRepository extends JpaRepository<Perfil, Integer> {
    Perfil findByNombre(String nombre);
}