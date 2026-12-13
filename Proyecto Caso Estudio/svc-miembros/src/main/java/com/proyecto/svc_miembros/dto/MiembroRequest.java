package com.proyecto.svc_miembros.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MiembroRequest {

    @NotBlank(message = "name is required")
    private String nombre;
    @NotBlank(message = "email is required")
    private String email;
    @NotBlank(message = "type is required")
    private String tipoMiembro;
    @NotBlank(message = "Date is required")
    private String fechaRegistro;
    private Integer prestamosActivos;

}
