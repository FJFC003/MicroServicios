package com.proyecto.svc_miembros.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.svc_miembros.dto.MiembroRequest;
import com.proyecto.svc_miembros.service.MiembroService;

import jakarta.validation.Valid;


@RestController
public class MiembrosController {

    @Autowired
    private MiembroService miembroService;

    @PostMapping
    public Map<String, Object> createMiembros(@Valid @RequestBody MiembroRequest dto){
        return miembroService.createMiempros(dto);
    }

    @GetMapping("/{id}")
    public Map<String, Object> retrieveMiembro(@PathVariable String id){
        return miembroService.retrieveMiembro(id);
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("servicio", "svc-miembros", "estado", "ok");
    }

}
