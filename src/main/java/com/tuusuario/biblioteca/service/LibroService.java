package com.tuusuario.biblioteca.service;

import com.tuusuario.biblioteca.model.Libro;
import com.tuusuario.biblioteca.repository.LibroRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class LibroService {
    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public Libro crearLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }

    public Optional<Libro> obtenerPorId(Long id) {
        return libroRepository.findById(id);
    }

    public Libro actualizarLibro(Long id, Libro datosLibro) {
        return libroRepository.findById(id).map(libro -> {
            libro.setTitulo(datosLibro.getTitulo());
            libro.setAutor(datosLibro.getAutor());
            libro.setAnioPublicacion(datosLibro.getAnioPublicacion());
            libro.setDisponible(datosLibro.isDisponible());
            return libroRepository.save(libro);
        }).orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }

    public void eliminarLibro(Long id) {
        libroRepository.deleteById(id);
    }

    public List<Libro> filtrarPorAutor(String autor) {
        return libroRepository.findByAutor(autor);
    }
}
