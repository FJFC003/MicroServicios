package com.proyecto.svc_catalogo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LibroRequest {


    @NotBlank(message = "El ISBN no puede estar vacío")
    private String isbn;
    @NotBlank(message = "El título no puede estar vacío")
    private String titulo;
    @NotBlank(message = "El autor no puede estar vacío")
    private String autor;
    @NotBlank(message = "El género no puede estar vacío")
    private String genero;
    @NotBlank(message = "El año de publicación no puede estar vacío")
    private Integer anioPublicacion;
    private boolean disponible;
    private Integer copiasDisponibles;
    private Integer copiastotales;

}
