package com.upeu.clientes.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteResponse {
    private Long id;
    private String nombre;
    private String telefono;
    private String email;
    private String estado;
    private Boolean interesado;
    private String descripcion;
}
