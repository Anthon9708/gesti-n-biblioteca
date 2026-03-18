package com.portfolio.biblioteca_api.service;

import com.portfolio.biblioteca_api.model.Autor;
import com.portfolio.biblioteca_api.repository.AutorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AutorServiceTest {

    @Mock
    private AutorRepository autorRepository;

    @InjectMocks
    private AutorService autorService;

    @Test
    void deberiaGuardarUnAutorConExito() {

        Autor autorParaGuardar = new Autor("Brandon Sanderson","USA");
        Autor autorGuardadoSimulado = new Autor("Brandon Sanderson","USA");
        autorGuardadoSimulado.setId(1L);

        when(autorRepository.save(any(Autor.class))).thenReturn(autorGuardadoSimulado);

        Autor resultado = autorService.guardarAutor(autorParaGuardar);

        assertNotNull(resultado, "El autor devuelto no debería ser nulo");
        assertEquals(1L, resultado.getId(), "El ID debería ser 1");
        assertEquals("Brandon Sanderson", resultado.getNombre(), "El nombre debe coincidir");
    }

    @Test
    void deberiaObtenerTodosLosAutores() {
        when(autorRepository.findAll()).thenReturn(List.of(new Autor(), new Autor()));
        List<Autor> resultado = autorService.obtenerTodosLosAutores();
        assertEquals(2, resultado.size());
        verify(autorRepository, times(1)).findAll();
    }

    @Test
    void deberiaBorrarAutorSiExiste() {
        when(autorRepository.existsById(1L)).thenReturn(true);
        autorService.borrarAutor(1L);
        verify(autorRepository).deleteById(1L);
    }

    @Test
    void deberiaLanzarExcepcionCuandoAutorNoExisteAlBorrar() {
        when(autorRepository.existsById(99L)).thenReturn(false);
        assertThrows(RuntimeException.class, () -> {
            autorService.borrarAutor(99L);
        });
        verify(autorRepository, never()).deleteById(anyLong());
    }
}
