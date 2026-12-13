package com.proyecto.svc_prestamos.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PrestamoRequest {

    @NotBlank(message = "isbn is required")
    private String isbn;
    @NotBlank(message = "miembroId is required")
    private String miembroId;
    @NotBlank(message = "Date is required")
    private String fechaPrestamo;
    @NotBlank(message = "Date is required")
    private String fechaDevolucionEstimada;
    @NotBlank(message = "Date is required")
    private String fechaDevolucionReal;
    @NotBlank(message = "State is required")
    private String estado;

}
