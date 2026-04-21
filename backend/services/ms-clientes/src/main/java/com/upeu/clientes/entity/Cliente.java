package com.upeu.clientes.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clientes")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(nullable = false, length = 20)
    private String telefono;

    @Column(nullable = false, length = 120, unique = true)
    private String email;

    @Column(nullable = false, length = 30)
    private String estado;

    @Column(nullable = false)
    private Boolean interesado;

    @Column(length = 255)
    private String descripcion;
}
