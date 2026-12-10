package com.proyecto.svc_catalogo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "libro")
public class Libro {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private String isbn;
    private String titulo;
    private String autor;
    private String genero;
    private Integer anioPublicacion;
    private boolean disponible;
    private Integer copiasDisponibles;
    private Integer copiastotales;

}
