package com.example.mascotas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Table("mascotas")
public record Mascota(
        @Id Long id,
        String nombre,
        String especie,
        String raza,
        @Column("fecha_nacimiento") LocalDate fechaNacimiento,
        @Column("dueno_nombre") String dueno_nombre,
        @Column("dueno_telefono") String dueno_telefono,
        @Column("created_at") LocalDateTime created_at
) {}
