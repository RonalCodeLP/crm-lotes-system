package com.upeu.lotes.service;

import com.upeu.lotes.dto.LoteRequest;
import com.upeu.lotes.dto.LoteResponse;

import java.util.List;

public interface LoteService {
    LoteResponse create(LoteRequest request);
    List<LoteResponse> findAll();
    LoteResponse findById(Long id);
    LoteResponse update(Long id, LoteRequest request);
    void delete(Long id);
}
