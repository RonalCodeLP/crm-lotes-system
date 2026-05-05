package com.upeu.pagos.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VentaDto {
    private Long id;
    private Long clienteId;
    private Long loteId;
    private String estado;
    private BigDecimal monto;
}


