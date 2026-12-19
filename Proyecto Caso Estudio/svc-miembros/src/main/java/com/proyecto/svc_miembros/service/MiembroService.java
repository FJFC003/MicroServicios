package com.proyecto.svc_miembros.service;

import java.util.Date;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.proyecto.svc_miembros.dto.MiembroRequest;
import com.proyecto.svc_miembros.model.Miembro;
import com.proyecto.svc_miembros.repository.MiembroRepository;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
public class MiembroService {

    @Autowired
    private MiembroRepository miembroRepository;

    @Autowired
    private StringRedisTemplate redis;

    @Autowired
    private ObjectMapper objectMapper;

    public Map<String, Object> createMiempros(MiembroRequest dto){

        String id = "Mie-" + UUID.randomUUID().toString();

        Miembro miembro = new Miembro();

        miembro.setId(id);
        miembro.setNombre(dto.getNombre());
        miembro.setEmail(dto.getEmail());
        miembro.setTipoMiembro(dto.getTipoMiembro());
        miembro.setFechaRegistro(new Date().toString());
        miembro.setPrestamosActivos(dto.getPrestamosActivos());

        miembroRepository.save(miembro);

        redis.delete("miembros:todos");

        return Map.of("mensaje:", "miembros creados exitosamente!", "id:", id);
    }

        public Map<String, Object> retrieveMiembro(String id){
            String cacheKey = "miembro:" + id;
            String cached = redis.opsForValue().get(cacheKey);

            if (cached != null) {
                try{
                    Map<String, Object> requestFromCache = objectMapper.readValue(cached, new TypeReference<Map<String, Object>>(){});
                    return Map.of("fuente: ", "Cache redis (~2m)", "datos: ", requestFromCache); 
                }catch(Exception e){
                    redis.delete((cacheKey));
                }
            }

            Optional<Miembro> MiembroOpt = miembroRepository.findById(id);

            if (MiembroOpt.isEmpty()){

                return Map.of("error: ", "miembros no encontrados: "+ id);
            }
            Miembro miembro = MiembroOpt.get();

            try{
                String jsonMiembro = objectMapper.writeValueAsString(miembro);
                redis.opsForValue().set(cacheKey, jsonMiembro, 120, TimeUnit.SECONDS);
            }catch(Exception e) {}

            return Map.of("fuente: ", "Base de datos POSTGRESQL", "datos: ", miembro);
        }
}
