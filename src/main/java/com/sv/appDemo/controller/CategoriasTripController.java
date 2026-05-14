package com.sv.appDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sv.appDemo.model.CategoriaTrip;
import com.sv.appDemo.service.ICategoriaTripService;

@Controller
@RequestMapping("/categorias")
public class CategoriasTripController {

    private final ICategoriaTripService categoriaService;

    @Autowired
    public CategoriasTripController(ICategoriaTripService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("categorias", categoriaService.buscarTodos());
        return "categoriasTrip/listCategoria";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("categoria", new CategoriaTrip());
        return "categoriasTrip/formCategoria";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Model model, RedirectAttributes attributes) {
        CategoriaTrip categoria = categoriaService.buscarPorId(id);

        if (categoria == null) {
            attributes.addFlashAttribute("error", "La categoría no existe.");
            return "redirect:/categorias/index";
        }

        model.addAttribute("categoria", categoria);
        return "categoriasTrip/formCategoria";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("categoria") CategoriaTrip categoria,
                       RedirectAttributes attributes) {

        categoriaService.guardar(categoria);

        if (categoria.getId() == null) {
            attributes.addFlashAttribute("msg", "Categoría guardada correctamente.");
        } else {
            attributes.addFlashAttribute("msg", "Categoría actualizada correctamente.");
        }

        return "redirect:/categorias/index";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes attributes) {
        try {
            categoriaService.eliminar(id);
            attributes.addFlashAttribute("msg", "Categoría eliminada correctamente.");
        } catch (DataIntegrityViolationException ex) {
            attributes.addFlashAttribute("error", "No se puede eliminar la categoría porque está asociada a uno o más trips.");
        } catch (Exception ex) {
            attributes.addFlashAttribute("error", "No se pudo eliminar la categoría.");
        }

        return "redirect:/categorias/index";
    }
}