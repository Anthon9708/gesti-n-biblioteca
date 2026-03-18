package com.portfolio.biblioteca_api.controller;

import com.portfolio.biblioteca_api.model.Autor;
import com.portfolio.biblioteca_api.service.AutorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    private List<Autor> obtenerAutores(){
        return autorService.obtenerTodosLosAutores();
    }

    @PostMapping
    private Autor crearAutor(@RequestBody Autor autor){
        return autorService.guardarAutor(autor);
    }

    @PutMapping("/{id}")
    public Autor actualizarAutor(@PathVariable Long id, @RequestBody Autor detallesAutor) {
        return autorService.actualizarAutor(id, detallesAutor);
    }

    @DeleteMapping("/{id}")
    public void borrarAutor(@PathVariable Long id) {
        autorService.borrarAutor(id);
    }
}
