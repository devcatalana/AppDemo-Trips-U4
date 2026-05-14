package com.sv.appDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sv.appDemo.model.Trip;

public interface ITripRepository extends JpaRepository<Trip, Integer> {
}