package com.proyecto.svc_catalogo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.svc_catalogo.dto.LibroRequest;
import com.proyecto.svc_catalogo.service.LibroService;

import jakarta.validation.Valid;

@RestController
public class LibroController {

    @Autowired
    private LibroService libroService;

    @PostMapping
    private Map<String, Object> createLibro(@Valid @RequestBody LibroRequest dto){
        return libroService.createLibro(dto);
    }

    @GetMapping("/{isbn}")
    private Map<String, Object> retrieveLibro(@PathVariable String isbn){
        return libroService.retrieveLibro(isbn);
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("servicio", "svc-catalogo", "estado", "ok");
    }

}
