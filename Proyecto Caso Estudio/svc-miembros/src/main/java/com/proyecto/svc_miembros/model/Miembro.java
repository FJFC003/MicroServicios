package com.proyecto.svc_miembros.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "miembros")
public class Miembro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    @Column(nullable = false)
    private String nombre;
    @Column(unique = true , nullable = false)
    private String email;
    @Column(nullable = false)
    private String tipoMiembro;
    @Column(nullable = false)
    private String fechaRegistro;
    @Column(nullable = false)
    private String prestamosActivo;

}