package com.upeu.lotes.dto;

import com.upeu.lotes.entity.EstadoLote;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoteRequest {

    @NotBlank(message = "El codigo es obligatorio")
    @Size(max = 30, message = "El codigo no debe superar los 30 caracteres")
    private String codigo;

    @NotBlank(message = "La ubicacion es obligatoria")
    @Size(max = 180, message = "La ubicacion no debe superar los 180 caracteres")
    private String ubicacion;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a cero")
    private BigDecimal precio;

    @NotNull(message = "El estado es obligatorio")
    private EstadoLote estado;
}


