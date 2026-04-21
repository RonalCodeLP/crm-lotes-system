package com.upeu.ventas.dto;

import com.upeu.ventas.entity.EstadoVenta;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VentaResponse {
    private Long id;
    private Long clienteId;
    private Long loteId;
    private EstadoVenta estado;
    private BigDecimal monto;
    private Boolean interesado;
    private String descripcion;
    private ClienteDto cliente;
    private LoteDto lote;
}
