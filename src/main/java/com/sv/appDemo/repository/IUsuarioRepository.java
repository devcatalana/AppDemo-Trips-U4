package com.sv.appDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sv.appDemo.model.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {
    Usuario findByUsername(String username);
}