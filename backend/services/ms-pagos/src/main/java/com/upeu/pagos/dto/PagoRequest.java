package com.upeu.pagos.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagoRequest {

    @NotNull(message = "ventaId es obligatorio")
    private Long ventaId;

    @NotNull(message = "monto es obligatorio")
    @Positive(message = "monto debe ser mayor a cero")
    private BigDecimal monto;

    @NotNull(message = "fecha es obligatoria")
    private LocalDate fecha;

    @NotBlank(message = "metodoPago es obligatorio")
    @Size(max = 50, message = "metodoPago no debe superar 50 caracteres")
    private String metodoPago;
}


