package es.iesteis.inventario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProductoEntrada(
    @NotBlank(message = "Escribe un nombre") @Size(max = 150) String nombre,
    @NotBlank(message = "Escribe una marca") @Size(max = 120) String marca
) {}
