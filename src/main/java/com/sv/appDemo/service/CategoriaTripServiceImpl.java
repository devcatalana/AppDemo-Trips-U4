package com.sv.appDemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sv.appDemo.model.CategoriaTrip;
import com.sv.appDemo.repository.ICategoriaTripRepository;

@Service
public class CategoriaTripServiceImpl implements ICategoriaTripService {

    private final ICategoriaTripRepository repo;

    @Autowired
    public CategoriaTripServiceImpl(ICategoriaTripRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<CategoriaTrip> buscarTodos() {
        return repo.findAll();
    }

    @Override
    public CategoriaTrip buscarPorId(Integer id) {
        if (id == null) {
            return null;
        }

        return repo.findById(id).orElse(null);
    }

    @Override
    public void guardar(CategoriaTrip categoria) {
        if (categoria == null) {
            return;
        }

        repo.save(categoria);
    }

    @Override
    public void eliminar(Integer id) {
        if (id == null) {
            return;
        }

        repo.deleteById(id);
    }
}