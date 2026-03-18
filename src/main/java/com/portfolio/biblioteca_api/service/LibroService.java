package com.portfolio.biblioteca_api.service;

import com.portfolio.biblioteca_api.model.Libro;
import com.portfolio.biblioteca_api.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public List<Libro> obtenerTodosLosLibros(){
        return libroRepository.findAll();
    }

    public Libro guardarLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    public Libro actualizarLibro(Long id, Libro detallesLibro){
        Libro libroExistente = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + id));

        libroExistente.setTitulo(detallesLibro.getTitulo());
        libroExistente.setIsbn(detallesLibro.getIsbn());

        return libroRepository.save(libroExistente);
    }

    public void borrarLibro(Long id){
        if(!libroRepository.existsById(id)){
            throw new RuntimeException("No se puede borrar. Libro no encontrado con el id: " + id);
        }
        libroRepository.deleteById(id);
    }
}
