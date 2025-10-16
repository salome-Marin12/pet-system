package com.example.mascotas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Table("mascotas")
public record Mascota(
        @Id Long id,
        @NotBlank String nombre,
        @NotBlank String especie,
        String raza,
        LocalDate fecha_nacimiento,
        @NotBlank String duenio_nombre,
        String duenio_telefono
) {}
