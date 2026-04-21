package com.upeu.ventas.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoteDto {
    private Long id;
    private String codigo;
    private String ubicacion;
    private BigDecimal precio;
    private String estado;
}


