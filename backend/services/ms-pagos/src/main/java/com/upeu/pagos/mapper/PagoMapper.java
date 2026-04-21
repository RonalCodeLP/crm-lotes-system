package com.upeu.pagos.mapper;

import com.upeu.pagos.dto.PagoRequest;
import com.upeu.pagos.dto.PagoResponse;
import com.upeu.pagos.entity.Pago;
import org.springframework.stereotype.Component;

@Component
public class PagoMapper {

    public Pago toEntity(PagoRequest request) {
        if (request == null) return null;
        return Pago.builder().ventaId(request.getVentaId()).monto(request.getMonto()).fecha(request.getFecha()).metodoPago(request.getMetodoPago()).build();
    }

    public PagoResponse toResponse(Pago entity) {
        if (entity == null) return null;
        return PagoResponse.builder().id(entity.getId()).ventaId(entity.getVentaId()).monto(entity.getMonto()).fecha(entity.getFecha()).metodoPago(entity.getMetodoPago()).build();
    }

    public void updateEntityFromRequest(Pago entity, PagoRequest request) {
        entity.setVentaId(request.getVentaId());
        entity.setMonto(request.getMonto());
        entity.setFecha(request.getFecha());
        entity.setMetodoPago(request.getMetodoPago());
    }
}
