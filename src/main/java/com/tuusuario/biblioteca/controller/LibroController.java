package com.tuusuario.biblioteca.controller;

import com.tuusuario.biblioteca.model.Libro;
import com.tuusuario.biblioteca.service.LibroService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {
    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @PostMapping
    public Libro crear(@RequestBody Libro libro) {
        return libroService.crearLibro(libro);
    }

    @GetMapping
    public List<Libro> listar(@RequestParam(required = false) String autor) {
        if (autor != null) {
            return libroService.filtrarPorAutor(autor);
        }
        return libroService.listarLibros();
    }

    @GetMapping("/{id}")
    public Libro obtenerPorId(@PathVariable Long id) {
        return libroService.obtenerPorId(id).orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }

    @PutMapping("/{id}")
    public Libro actualizar(@PathVariable Long id, @RequestBody Libro libro) {
        return libroService.actualizarLibro(id, libro);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        libroService.eliminarLibro(id);
    }
}
