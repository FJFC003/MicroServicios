package com.proyecto.svc_catalogo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "libro")
public class Libro {

    @Id
    private String isbn;
    private String titulo;
    private String autor;
    private String genero;
    private Integer anioPublicacion;
    private Boolean disponible;
    private Integer copiasDisponibles;
    private Integer copiasTotales;

}
