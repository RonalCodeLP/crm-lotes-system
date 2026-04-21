package com.upeu.clientes.service;

import com.upeu.clientes.dto.ClienteRequest;
import com.upeu.clientes.dto.ClienteResponse;

import java.util.List;

public interface ClienteService {
    ClienteResponse create(ClienteRequest request);
    List<ClienteResponse> findAll();
    ClienteResponse findById(Long id);
    ClienteResponse update(Long id, ClienteRequest request);
    void delete(Long id);
}
