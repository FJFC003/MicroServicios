package com.proyecto.svc_miembros.service;

import java.time.Duration;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.proyecto.svc_miembros.dto.MiembroRequest;
import com.proyecto.svc_miembros.model.Miembro;
import com.proyecto.svc_miembros.repository.MiembroRepository;

import tools.jackson.databind.ObjectMapper;

@Service
public class MiembroService {

    @Autowired
    private MiembroRepository miembroRepository;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    public Miembro crearMiembro(MiembroRequest dto) {
        Miembro miembro = new Miembro();
        miembro.setId("M" + String.format("%03d", miembroRepository.count() + 1));
        miembro.setNombre(dto.getNombre());
        miembro.setEmail(dto.getEmail());
        miembro.setTipoMiembro(dto.getTipoMiembro());
        miembro.setFechaRegistro(new Date().toString());
        miembro.setPrestamosActivos(0);
        return miembroRepository.save(miembro);
    }

    public Map<String, Object> obtenerPorId(String id) {
        String key = "miembro:" + id;
        Map<String, Object> respuesta = new LinkedHashMap<>();

        String cached = redisTemplate.opsForValue().get(key);
        if (cached != null) {
            Miembro miembro = objectMapper.readValue(cached, Miembro.class);
            respuesta.put("fuente", "CACHE Redis");
            respuesta.put("datos", miembro);
            return respuesta;
        }

        Miembro miembro = miembroRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Miembro no encontrado: " + id));

        redisTemplate.opsForValue().set(
                key,
                objectMapper.writeValueAsString(miembro),
                Duration.ofSeconds(120)
        );

        respuesta.put("fuente", "BASE DE DATOS");
        respuesta.put("datos", miembro);
        return respuesta;
    }
}
