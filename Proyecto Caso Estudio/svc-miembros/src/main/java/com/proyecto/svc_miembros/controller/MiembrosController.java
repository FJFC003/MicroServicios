package com.proyecto.svc_miembros.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class MiembrosController {

    @GetMapping("/health")
    public Map<String, Object> health(){
        return Map.of("miebro","svc-miembros");
    }

}
