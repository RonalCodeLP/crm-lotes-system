package com.upeu.pagos.dto;

import lombok.*;

import java.math.BigDecimal;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagoResponse {
    private Long id;
    private Long ventaId;
    private BigDecimal monto;
    private LocalDate fecha;
    private String metodoPago;
}


