package com.cibertec.t2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/**
 * DTO de entrada para solicitar la reserva de ejemplares de un libro.
 */
@Schema(description = "Solicitud de reserva de ejemplares")
public class ReservaRequest {

    @Schema(description = "Cantidad de ejemplares a reservar", example = "3")
    @NotNull(message = "La cantidad a reservar es obligatoria")
    private Integer cantidad;

    public ReservaRequest() {
    }

    public ReservaRequest(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}
