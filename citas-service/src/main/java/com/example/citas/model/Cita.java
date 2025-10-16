package com.example.citas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Table("citas")
public record Cita(
        @Id Long id,
        @NotNull Long mascota_id,
        @NotNull @FutureOrPresent LocalDateTime fecha,
        @NotBlank String motivo,
        @NotBlank String veterinario,
        String estado
) {}
