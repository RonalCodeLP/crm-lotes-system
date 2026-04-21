package com.upeu.ventas.service.impl;

import com.upeu.ventas.client.ClientesClient;
import com.upeu.ventas.client.LotesClient;
import com.upeu.ventas.dto.ClienteDto;
import com.upeu.ventas.dto.LoteDto;
import com.upeu.ventas.dto.VentaRequest;
import com.upeu.ventas.dto.VentaResponse;
import com.upeu.ventas.entity.Venta;
import com.upeu.ventas.exception.ResourceNotFoundException;
import com.upeu.ventas.mapper.VentaMapper;
import com.upeu.ventas.repository.VentaRepository;
import com.upeu.ventas.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final VentaMapper ventaMapper;
    private final ClientesClient clientesClient;
    private final LotesClient lotesClient;

    @Override
    @Transactional
    public VentaResponse create(VentaRequest request) {
        clientesClient.findById(request.getClienteId());
        lotesClient.findById(request.getLoteId());
        return ventaMapper.toResponse(ventaRepository.save(ventaMapper.toEntity(request)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentaResponse> findAll() {
        return ventaRepository.findAll().stream().map(ventaMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VentaResponse findById(Long id) {
        return ventaMapper.toResponse(getById(id));
    }

    @Override
    @Transactional
    public VentaResponse update(Long id, VentaRequest request) {
        clientesClient.findById(request.getClienteId());
        lotesClient.findById(request.getLoteId());
        Venta venta = getById(id);
        ventaMapper.updateEntityFromRequest(venta, request);
        return ventaMapper.toResponse(ventaRepository.save(venta));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        getById(id);
        ventaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public VentaResponse findDetalleById(Long id) {
        Venta venta = getById(id);
        ClienteDto cliente = null;
        LoteDto lote = null;
        try { cliente = clientesClient.findById(venta.getClienteId()); } catch (Exception ignored) {}
        try { lote = lotesClient.findById(venta.getLoteId()); } catch (Exception ignored) {}

        VentaResponse response = ventaMapper.toResponse(venta);
        response.setCliente(cliente);
        response.setLote(lote);
        return response;
    }

    private Venta getById(Long id) {
        return ventaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Venta con id " + id + " no encontrada"));
    }
}
