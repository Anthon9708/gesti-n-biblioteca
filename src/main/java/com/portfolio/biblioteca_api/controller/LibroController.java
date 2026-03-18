package com.portfolio.biblioteca_api.controller;

import com.portfolio.biblioteca_api.model.Libro;
import com.portfolio.biblioteca_api.service.LibroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping
    public List<Libro> obtenerLibros(){
       return libroService.obtenerTodosLosLibros();
    }

    @PostMapping
    public Libro crearLibro(@RequestBody Libro libro){
        return libroService.guardarLibro(libro);
    }

    @PutMapping("/{id}")
    public Libro actualizarLibro(@PathVariable Long id, @RequestBody Libro detallesLibro){
        return libroService.actualizarLibro(id,detallesLibro);
    }

    @DeleteMapping("/{id}")
    public void borrarLibro(@PathVariable Long id){
        libroService.borrarLibro(id);
    }
}
