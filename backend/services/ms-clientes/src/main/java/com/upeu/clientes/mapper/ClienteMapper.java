package com.upeu.clientes.mapper;

import com.upeu.clientes.dto.ClienteRequest;
import com.upeu.clientes.dto.ClienteResponse;
import com.upeu.clientes.entity.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public Cliente toEntity(ClienteRequest request) {
        if (request == null) return null;
        return Cliente.builder()
                .nombre(request.getNombre())
                .telefono(request.getTelefono())
                .email(request.getEmail())
                .estado(request.getEstado())
                .interesado(request.getInteresado())
                .descripcion(request.getDescripcion())
                .build();
    }

    public ClienteResponse toResponse(Cliente entity) {
        if (entity == null) return null;
        return ClienteResponse.builder()
                .id(entity.getId())
                .nombre(entity.getNombre())
                .telefono(entity.getTelefono())
                .email(entity.getEmail())
                .estado(entity.getEstado())
                .interesado(entity.getInteresado())
                .descripcion(entity.getDescripcion())
                .build();
    }

    public void updateEntityFromRequest(Cliente entity, ClienteRequest request) {
        entity.setNombre(request.getNombre());
        entity.setTelefono(request.getTelefono());
        entity.setEmail(request.getEmail());
        entity.setEstado(request.getEstado());
        entity.setInteresado(request.getInteresado());
        entity.setDescripcion(request.getDescripcion());
    }
}
