package com.sv.appDemo.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sv.appDemo.model.CategoriaTrip;
import com.sv.appDemo.model.Trip;
import com.sv.appDemo.service.ICategoriaTripService;
import com.sv.appDemo.service.ITripService;

@Controller
@RequestMapping("/trips")
public class TripController {

    private final ITripService tripService;
    private final ICategoriaTripService categoriaService;

    @Autowired
    public TripController(ITripService tripService, ICategoriaTripService categoriaService) {
        this.tripService = tripService;
        this.categoriaService = categoriaService;
    }

    @ModelAttribute("categorias")
    public List<CategoriaTrip> cargarCategorias() {
        return categoriaService.buscarTodos();
    }

    @GetMapping({ "", "/" })
    public String root() {
        return "redirect:/trips/index";
    }

    @GetMapping("/index")
    public String mostrarIndex(Model model) {
        model.addAttribute("trips", tripService.buscarTodos());
        return "trips/listTrips";
    }

    @GetMapping("/create")
    public String crear(Model model) {
        Trip trip = new Trip();
        trip.setCategoria(new CategoriaTrip());
        trip.setEstatus("CREADA");
        trip.setDestacado(0);

        model.addAttribute("trip", trip);
        return "trips/formTrip";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable("id") Integer id,
            Model model,
            RedirectAttributes attributes) {

        Trip trip = tripService.buscarPorId(id);

        if (trip == null) {
            attributes.addFlashAttribute("error", "El trip no existe.");
            return "redirect:/trips/index";
        }

        if (trip.getCategoria() == null) {
            trip.setCategoria(new CategoriaTrip());
        }

        model.addAttribute("trip", trip);
        return "trips/formTrip";
    }

    @PostMapping("/save")
    public String guardar(Trip trip,
            BindingResult result,
            Model model,
            RedirectAttributes attributes) {

        if (result.hasErrors()) {
            if (trip.getCategoria() == null) {
                trip.setCategoria(new CategoriaTrip());
            }
            model.addAttribute("trip", trip);
            return "trips/formTrip";
        }

        boolean esNuevo = trip.getId() == null;

        tripService.guardar(trip);

        if (esNuevo) {
            attributes.addFlashAttribute("msg", "Registro guardado correctamente.");
        } else {
            attributes.addFlashAttribute("msg", "Registro actualizado correctamente.");
        }

        return "redirect:/trips/index";
    }

    @GetMapping("/view/{id}")
    public String verDetalle(@PathVariable("id") Integer id,
            Model model,
            RedirectAttributes attributes) {

        Trip trip = tripService.buscarPorId(id);

        if (trip == null) {
            attributes.addFlashAttribute("error", "El trip no existe.");
            return "redirect:/trips/index";
        }

        model.addAttribute("trip", trip);
        return "trips/detalle";
    }

    @GetMapping("/delete/{id}")
    public String eliminarPorPath(@PathVariable("id") Integer id, RedirectAttributes attributes) {
        return eliminarTrip(id, attributes);
    }

    @GetMapping("/delete")
    public String eliminarPorParametro(@RequestParam(value = "id", required = false) Integer id,
            RedirectAttributes attributes) {
        return eliminarTrip(id, attributes);
    }

    private String eliminarTrip(Integer id, RedirectAttributes attributes) {
        if (id == null) {
            attributes.addFlashAttribute("error", "No se recibió el id del Trip a eliminar.");
            return "redirect:/trips/index";
        }

        try {
            tripService.eliminar(id);
            attributes.addFlashAttribute("msg", "Trip eliminado correctamente.");
        } catch (Exception ex) {
            attributes.addFlashAttribute("error", "No se pudo eliminar el Trip.");
        }

        return "redirect:/trips/index";
    }

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        sdf.setLenient(false);
        binder.registerCustomEditor(Date.class, new CustomDateEditor(sdf, false));
    }
}