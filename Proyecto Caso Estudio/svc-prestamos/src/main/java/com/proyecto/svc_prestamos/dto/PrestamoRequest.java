package com.proyecto.svc_prestamos.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PrestamoRequest {

    @NotBlank(message = "isbn is required")
    private String isbn;
    @NotBlank(message = "miembroId is required")
    private String miembroId;
    private String fechaPrestamo;
    private String fechaDevolucionEstimada;
    private String fechaDevolucionReal;
    private String estado;

}
