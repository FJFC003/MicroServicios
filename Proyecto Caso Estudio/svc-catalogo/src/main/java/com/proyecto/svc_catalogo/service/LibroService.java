package com.proyecto.svc_catalogo.service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.proyecto.svc_catalogo.dto.LibroRequest;
import com.proyecto.svc_catalogo.model.Libro;
import com.proyecto.svc_catalogo.repository.LibroRepository;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired 
    private StringRedisTemplate redis;

    @Autowired
    private ObjectMapper objectMapper;

    public Map<String, Object> createLibro(LibroRequest dto){
        String isbn = "Lib-" + UUID.randomUUID().toString();
        Libro libro = new Libro();

        libro.setIsbn(isbn);
        libro.setTitulo(dto.getTitulo());
        libro.setAutor(dto.getAutor());
        libro.setGenero(dto.getGenero());
        libro.setAnioPublicacion(dto.getAnioPublicacion());
        libro.setCopiasDisponibles(dto.getCopiasDisponibles());
        libro.setCopiasTotales(dto.getCopiasTotales());
        libro.setDisponible(true);

        libroRepository.save(libro);
        redis.delete("Libros: todos");
        return Map.of("mensaje: ", "libro creado exitosamente!", "id: ", isbn);
    }

    public Map<String, Object> retrieveLibro(String isbn){
        String cacheKey = "libro: "+isbn;
        String cached = redis.opsForValue().get(cacheKey);

        if (cached != null) {
            try{
                Map<String, Object> requestFromCache = objectMapper.readValue(
                    cached, new TypeReference<Map<String, Object>>(){});
                return Map.of("fuente: ", "Cache redis (~2m)", "datos: ", requestFromCache);
            }catch(Exception e){
                redis.delete((cacheKey));
            }
        }

        Optional<Libro> libroOpt = libroRepository.findById(isbn);
        if(libroOpt.isEmpty()){
            return Map.of("error: ", "Libro no encontrado: "+isbn);
        }

        Libro libro = libroOpt.get();

        try{
            String jsonLibro = objectMapper.writeValueAsString(libro);
            redis.opsForValue().set(cacheKey, jsonLibro, 60, TimeUnit.SECONDS);
        }catch(Exception e){}
        return Map.of("fuente: ", "BASE DE DATOS POSTGRESQL","datos: ", libro);
    }

}
