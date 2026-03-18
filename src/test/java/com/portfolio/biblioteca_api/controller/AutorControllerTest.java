package com.portfolio.biblioteca_api.controller;

import com.portfolio.biblioteca_api.model.Autor;
import com.portfolio.biblioteca_api.service.AutorService;
import org.junit.jupiter.api.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AutorController.class)
public class AutorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AutorService autorService;

    void deberiaDevolverListaDeAutoresYEstado200() throws Exception {
        Autor autor = new Autor("J.R.R. Tolkien","Britanico");
        autor.setId(1L);

        when(autorService.obtenerTodosLosAutores()).thenReturn(List.of(autor));
        mockMvc.perform(get("/api/autores")
                .contentType(String.valueOf(MediaType.APPLICATION_JSON)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("J.R.R. Tolkien"));

    }
}
