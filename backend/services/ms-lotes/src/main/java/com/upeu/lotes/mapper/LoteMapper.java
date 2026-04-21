package com.upeu.lotes.mapper;

import com.upeu.lotes.dto.LoteRequest;
import com.upeu.lotes.dto.LoteResponse;
import com.upeu.lotes.entity.Lote;
import org.springframework.stereotype.Component;

@Component
public class LoteMapper {

    public Lote toEntity(LoteRequest request) {
        if (request == null) return null;
        return Lote.builder().codigo(request.getCodigo()).ubicacion(request.getUbicacion()).precio(request.getPrecio()).estado(request.getEstado()).build();
    }

    public LoteResponse toResponse(Lote entity) {
        if (entity == null) return null;
        return LoteResponse.builder().id(entity.getId()).codigo(entity.getCodigo()).ubicacion(entity.getUbicacion()).precio(entity.getPrecio()).estado(entity.getEstado()).build();
    }

    public void updateEntityFromRequest(Lote entity, LoteRequest request) {
        entity.setCodigo(request.getCodigo());
        entity.setUbicacion(request.getUbicacion());
        entity.setPrecio(request.getPrecio());
        entity.setEstado(request.getEstado());
    }
}
