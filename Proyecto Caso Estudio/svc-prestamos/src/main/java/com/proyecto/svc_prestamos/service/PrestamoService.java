package com.proyecto.svc_prestamos.service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.proyecto.svc_prestamos.dto.PrestamoRequest;
import com.proyecto.svc_prestamos.model.Prestamo;
import com.proyecto.svc_prestamos.repository.PrestamoRepository;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
public class PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private StringRedisTemplate redis;

    @Autowired
    private ObjectMapper objectMapper;

    public Map<String, Object> createPrestamo(PrestamoRequest dto){
        String id = "PRE-" + UUID.randomUUID().toString();
        Prestamo prestamo = new Prestamo();

        prestamo.setId(id);
        prestamo.setIsbn(dto.getIsbn());
        prestamo.setMiembroId(dto.getMiembroId());
        prestamo.setFechaPrestamo(dto.getFechaPrestamo());
        prestamo.setFechaDevolucionReal(dto.getFechaDevolucionReal());
        prestamo.setFechaDevolucionEstimada(dto.getFechaDevolucionEstimada());
        prestamo.setEstado(dto.getEstado());

        prestamoRepository.save(prestamo);
        redis.delete("prestamos: todos");
        return Map.of("mensaje: ", "prestamo creado exitosamente!", "id", id);
    }

    public Map<String, Object> retrievePrestamo(String id){
        String cachaKey = "prestamo: "+id;
        String cached = redis.opsForValue().get(cachaKey);

        if (cached != null) {
            try{
                Map<String, Object> requestFromCache = objectMapper.readValue(
                    cached, new TypeReference<Map<String, Object>>(){});
                    return Map.of("fuente: ", "Cache redis (~2m)", "datos: ", requestFromCache);
            }catch(Exception e){
                redis.delete((cachaKey));
            }
        }

        Optional<Prestamo> prestamoOpt = prestamoRepository.findById(id);

        if (prestamoOpt.isEmpty()) {
            return Map.of("error: ", "Pedido no encontrado: "+id);
        }
        Prestamo prestamo = prestamoOpt.get();

        try{
            String jsonPrestamo = objectMapper.writeValueAsString(prestamo);
            redis.opsForValue().set(cachaKey, jsonPrestamo, 60, TimeUnit.SECONDS);
        }catch(Exception e){}
        return Map.of("fuente: ", "BASE DE DATOS POSTGRESQL", "datos: ", prestamo);
    }

}
