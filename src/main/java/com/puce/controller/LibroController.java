package com.puce.controller;

import com.puce.entity.Libro;
import com.puce.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // Muestra el formulario y la lista de libros
    @GetMapping
    public String listarLibros(Model model) {

        model.addAttribute("libro", new Libro());

        model.addAttribute("libros", libroService.listarLibros());

        return "pages/libroForm";
    }

    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("libros", libroService.listarLibros());
        return "pages/libroForm";
    }

    // Guarda un libro nuevo o los cambios de uno existente
    @PostMapping("/guardar")
    public String guardarLibro(@Valid @ModelAttribute("libro") Libro libro,
                               BindingResult resultado, Model model) {
        if (resultado.hasErrors()) {
            model.addAttribute("libros", libroService.listarLibros());
            return "pages/libroForm";
        }

        libroService.guardarLibro(libro);
        return "redirect:/libros";
    }

    // Carga los datos del libro seleccionado en el formulario
    @GetMapping("/editar/{id}")
    public String editarLibro(@PathVariable Long id, Model model) {
        Libro libro = libroService.buscarPorId(id);
        if (libro == null) {
            return "redirect:/libros";
        }
        model.addAttribute("libro", libro);
        model.addAttribute("libros", libroService.listarLibros());
        return "pages/libroForm";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id) {
        libroService.eliminarLibro(id);
        return "redirect:/libros";
    }
}
