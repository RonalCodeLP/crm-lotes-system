package com.upeu.lotes.service.impl;

import com.upeu.lotes.dto.LoteRequest;
import com.upeu.lotes.dto.LoteResponse;
import com.upeu.lotes.entity.Lote;
import com.upeu.lotes.exception.ResourceNotFoundException;
import com.upeu.lotes.mapper.LoteMapper;
import com.upeu.lotes.repository.LoteRepository;
import com.upeu.lotes.service.LoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoteServiceImpl implements LoteService {

    private final LoteRepository loteRepository;
    private final LoteMapper loteMapper;

    @Override
    @Transactional
    public LoteResponse create(LoteRequest request) {
        return loteMapper.toResponse(loteRepository.save(loteMapper.toEntity(request)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoteResponse> findAll() {
        return loteRepository.findAll().stream().map(loteMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LoteResponse findById(Long id) {
        return loteMapper.toResponse(getById(id));
    }

    @Override
    @Transactional
    public LoteResponse update(Long id, LoteRequest request) {
        Lote lote = getById(id);
        loteMapper.updateEntityFromRequest(lote, request);
        return loteMapper.toResponse(loteRepository.save(lote));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        getById(id);
        loteRepository.deleteById(id);
    }

    private Lote getById(Long id) {
        return loteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Lote con id " + id + " no encontrado"));
    }
}
