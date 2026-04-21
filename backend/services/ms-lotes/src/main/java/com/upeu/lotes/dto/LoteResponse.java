package com.upeu.lotes.dto;

import com.upeu.lotes.entity.EstadoLote;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoteResponse {
    private Long id;
    private String codigo;
    private String ubicacion;
    private BigDecimal precio;
    private EstadoLote estado;
}


