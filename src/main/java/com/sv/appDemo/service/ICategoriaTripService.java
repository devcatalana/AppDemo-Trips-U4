package com.sv.appDemo.service;

import java.util.List;
import com.sv.appDemo.model.CategoriaTrip;

public interface ICategoriaTripService {

    List<CategoriaTrip> buscarTodos();

    CategoriaTrip buscarPorId(Integer id);

    void guardar(CategoriaTrip categoria);

    void eliminar(Integer id);
}