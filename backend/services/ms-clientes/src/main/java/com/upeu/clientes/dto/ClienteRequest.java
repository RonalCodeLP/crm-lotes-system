package com.upeu.clientes.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120, message = "El nombre no debe superar los 120 caracteres")
    private String nombre;

    @NotBlank(message = "El telefono es obligatorio")
    @Size(max = 20, message = "El telefono no debe superar los 20 caracteres")
    private String telefono;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe ser valido")
    @Size(max = 120, message = "El email no debe superar los 120 caracteres")
    private String email;

    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 30, message = "El estado no debe superar los 30 caracteres")
    private String estado;

    @NotNull(message = "El indicador de interesado es obligatorio")
    private Boolean interesado;

    @Size(max = 255, message = "La descripcion no debe superar los 255 caracteres")
    private String descripcion;
}
