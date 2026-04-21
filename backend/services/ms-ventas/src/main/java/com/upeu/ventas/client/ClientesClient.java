package com.upeu.ventas.client;

import com.upeu.ventas.dto.ClienteDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-clientes", url = "${clients.ms-clientes.url}")
public interface ClientesClient {

    @GetMapping("/api/v1/clientes/{id}")
    ClienteDto findById(@PathVariable("id") Long id);
}
