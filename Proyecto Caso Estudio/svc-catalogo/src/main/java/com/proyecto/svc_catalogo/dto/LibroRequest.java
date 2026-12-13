package com.proyecto.svc_catalogo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
    @NotNull
    private Integer anioPublicacion;
    @NotNull
    private Boolean disponible;
    @NotNull
    private Integer copiasDisponibles;
    @NotNull
    private Integer copiasTotales;

}
