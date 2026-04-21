package com.upeu.ventas.mapper;

import com.upeu.ventas.dto.VentaRequest;
import com.upeu.ventas.dto.VentaResponse;
import com.upeu.ventas.entity.Venta;
import org.springframework.stereotype.Component;

@Component
public class VentaMapper {

    public Venta toEntity(VentaRequest request) {
        if (request == null) return null;
        return Venta.builder()
                .clienteId(request.getClienteId())
                .loteId(request.getLoteId())
                .estado(request.getEstado())
                .monto(request.getMonto())
                .interesado(request.getInteresado())
                .descripcion(request.getDescripcion())
                .build();
    }

    public VentaResponse toResponse(Venta entity) {
        if (entity == null) return null;
        return VentaResponse.builder()
                .id(entity.getId())
                .clienteId(entity.getClienteId())
                .loteId(entity.getLoteId())
                .estado(entity.getEstado())
                .monto(entity.getMonto())
                .interesado(entity.getInteresado())
                .descripcion(entity.getDescripcion())
                .build();
    }

    public void updateEntityFromRequest(Venta entity, VentaRequest request) {
        entity.setClienteId(request.getClienteId());
        entity.setLoteId(request.getLoteId());
        entity.setEstado(request.getEstado());
        entity.setMonto(request.getMonto());
        entity.setInteresado(request.getInteresado());
        entity.setDescripcion(request.getDescripcion());
    }
}
