package com.examen.msproductos.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record ProductoRequest(
        @NotBlank String nombre,
        String descripcion,
        String imagenUrl,
        @NotNull @Min(1) BigDecimal precio,
        @NotNull @Min(0) Integer stock
) {}