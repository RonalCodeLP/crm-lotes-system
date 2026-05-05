package com.upeu.ventas.client;

import com.upeu.ventas.dto.LoteDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-lotes", url = "${clients.ms-lotes.url}")
public interface LotesClient {

    @GetMapping("/api/v1/lotes/{id}")
    LoteDto findById(@PathVariable("id") Long id);
}
