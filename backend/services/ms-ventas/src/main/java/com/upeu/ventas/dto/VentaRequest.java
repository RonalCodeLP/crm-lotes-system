package com.upeu.ventas.dto;

import com.upeu.ventas.entity.EstadoVenta;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VentaRequest {

    @NotNull(message = "clienteId es obligatorio")
    private Long clienteId;

    @NotNull(message = "loteId es obligatorio")
    private Long loteId;

    @NotNull(message = "estado es obligatorio")
    private EstadoVenta estado;

    @NotNull(message = "monto es obligatorio")
    @Positive(message = "monto debe ser mayor a cero")
    private BigDecimal monto;

    @NotNull(message = "El indicador de interesado es obligatorio")
    private Boolean interesado;

    @Size(max = 255, message = "La descripcion no debe superar los 255 caracteres")
    private String descripcion;
}
