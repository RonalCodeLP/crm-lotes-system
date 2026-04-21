package com.upeu.pagos.client;

import com.upeu.pagos.dto.VentaDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-ventas", url = "${clients.ms-ventas.url}")
public interface VentasClient {

    @GetMapping("/api/v1/ventas/{id}")
    VentaDto findById(@PathVariable("id") Long id);
}
