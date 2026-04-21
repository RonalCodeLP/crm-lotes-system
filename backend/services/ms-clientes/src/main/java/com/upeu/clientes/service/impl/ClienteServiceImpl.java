package com.upeu.clientes.service.impl;

import com.upeu.clientes.dto.ClienteRequest;
import com.upeu.clientes.dto.ClienteResponse;
import com.upeu.clientes.entity.Cliente;
import com.upeu.clientes.exception.ResourceNotFoundException;
import com.upeu.clientes.mapper.ClienteMapper;
import com.upeu.clientes.repository.ClienteRepository;
import com.upeu.clientes.service.ClienteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Override
    @Transactional
    public ClienteResponse create(ClienteRequest request) {
        Cliente saved = clienteRepository.save(clienteMapper.toEntity(request));
        return clienteMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteResponse> findAll() {
        return clienteRepository.findAll().stream().map(clienteMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteResponse findById(Long id) {
        return clienteMapper.toResponse(getById(id));
    }

    @Override
    @Transactional
    public ClienteResponse update(Long id, ClienteRequest request) {
        Cliente cliente = getById(id);
        clienteMapper.updateEntityFromRequest(cliente, request);
        return clienteMapper.toResponse(clienteRepository.save(cliente));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        getById(id);
        clienteRepository.deleteById(id);
    }

    private Cliente getById(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente con id " + id + " no encontrado"));
    }
}
