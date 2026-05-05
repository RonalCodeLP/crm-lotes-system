package com.upeu.pagos.service.impl;

import com.upeu.pagos.client.VentasClient;
import com.upeu.pagos.dto.PagoRequest;
import com.upeu.pagos.dto.PagoResponse;
import com.upeu.pagos.entity.Pago;
import com.upeu.pagos.exception.ResourceNotFoundException;
import com.upeu.pagos.mapper.PagoMapper;
import com.upeu.pagos.repository.PagoRepository;
import com.upeu.pagos.service.PagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PagoServiceImpl implements PagoService {

    private final PagoRepository pagoRepository;
    private final PagoMapper pagoMapper;
    private final VentasClient ventasClient;

    @Override
    @Transactional
    public PagoResponse create(PagoRequest request) {
        ventasClient.findById(request.getVentaId());
        return pagoMapper.toResponse(pagoRepository.save(pagoMapper.toEntity(request)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PagoResponse> findAll() {
        return pagoRepository.findAll().stream().map(pagoMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PagoResponse findById(Long id) {
        return pagoMapper.toResponse(getById(id));
    }

    @Override
    @Transactional
    public PagoResponse update(Long id, PagoRequest request) {
        ventasClient.findById(request.getVentaId());
        Pago pago = getById(id);
        pagoMapper.updateEntityFromRequest(pago, request);
        return pagoMapper.toResponse(pagoRepository.save(pago));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        getById(id);
        pagoRepository.deleteById(id);
    }

    private Pago getById(Long id) {
        return pagoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pago con id " + id + " no encontrado"));
    }
}
