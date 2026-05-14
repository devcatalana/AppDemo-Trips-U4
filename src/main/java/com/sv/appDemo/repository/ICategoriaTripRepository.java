package com.sv.appDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sv.appDemo.model.CategoriaTrip;

public interface ICategoriaTripRepository extends JpaRepository<CategoriaTrip, Integer> {
}