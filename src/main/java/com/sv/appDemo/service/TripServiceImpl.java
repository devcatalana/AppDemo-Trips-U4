package com.sv.appDemo.service;

import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sv.appDemo.model.CategoriaTrip;
import com.sv.appDemo.model.Trip;
import com.sv.appDemo.repository.ICategoriaTripRepository;
import com.sv.appDemo.repository.ITripRepository;

@Service
public class TripServiceImpl implements ITripService {

    private final ITripRepository tripRepo;
    private final ICategoriaTripRepository categoriaRepo;

    @Autowired
    public TripServiceImpl(ITripRepository tripRepo, ICategoriaTripRepository categoriaRepo) {
        this.tripRepo = tripRepo;
        this.categoriaRepo = categoriaRepo;
    }

    @Override
    public List<Trip> buscarTodos() {
        List<Trip> lista = new LinkedList<Trip>();
        for (Trip t : tripRepo.findAll()) {
            lista.add(t);
        }
        return lista;
    }

    @Override
    public Trip buscarPorId(Integer idTrip) {
        if (idTrip == null) {
            return null;
        }
        return tripRepo.findById(idTrip).orElse(null);
    }

    @Override
    public void guardar(Trip trip) {
        if (trip == null) {
            return;
        }

        if (trip.getCategoria() != null && trip.getCategoria().getId() != null) {
            CategoriaTrip cat = categoriaRepo.findById(trip.getCategoria().getId()).orElse(null);
            trip.setCategoria(cat);
        } else {
            trip.setCategoria(null);
        }

        tripRepo.save(trip);
    }

    @Override
    public void eliminar(Integer idTrip) {
        if (idTrip == null) {
            return;
        }

        tripRepo.deleteById(idTrip);
    }
}