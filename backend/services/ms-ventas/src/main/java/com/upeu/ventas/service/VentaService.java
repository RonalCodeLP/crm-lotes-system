package com.upeu.ventas.service;

import com.upeu.ventas.dto.VentaRequest;
import com.upeu.ventas.dto.VentaResponse;

import java.util.List;

public interface VentaService {
    VentaResponse create(VentaRequest request);
    List<VentaResponse> findAll();
    VentaResponse findById(Long id);
    VentaResponse update(Long id, VentaRequest request);
    void delete(Long id);
    VentaResponse findDetalleById(Long id);
}
