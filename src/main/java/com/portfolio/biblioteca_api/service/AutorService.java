package com.portfolio.biblioteca_api.service;

import com.portfolio.biblioteca_api.model.Autor;
import com.portfolio.biblioteca_api.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<Autor> obtenerTodosLosAutores(){
        return autorRepository.findAll();
    }

    public Autor guardarAutor(Autor autor){
        return autorRepository.save(autor);
    }

    public Autor actualizarAutor(Long id, Autor detallesAutor) {
        Autor autorExistente = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado con id: " + id));

        autorExistente.setNombre(detallesAutor.getNombre());
        autorExistente.setNacionalidad(detallesAutor.getNacionalidad());

        return autorRepository.save(autorExistente);
    }

    public void borrarAutor(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new RuntimeException("No se puede borrar. Autor no encontrado.");
        }
        autorRepository.deleteById(id);
    }
}
