package com.upeu.lotes.controller;

import com.upeu.lotes.dto.LoteRequest;
import com.upeu.lotes.dto.LoteResponse;
import com.upeu.lotes.service.LoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lotes")
@RequiredArgsConstructor
public class LoteController {

    private final LoteService loteService;

    @PostMapping
    public ResponseEntity<LoteResponse> create(@Valid @RequestBody LoteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(loteService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<LoteResponse>> findAll() {
        return ResponseEntity.ok(loteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoteResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(loteService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoteResponse> update(@PathVariable Long id, @Valid @RequestBody LoteRequest request) {
        return ResponseEntity.ok(loteService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        loteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
