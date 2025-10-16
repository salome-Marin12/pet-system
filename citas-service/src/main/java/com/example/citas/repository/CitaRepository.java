package com.example.citas.repository;

import com.example.citas.model.Cita;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;

public interface CitaRepository extends ReactiveCrudRepository<Cita, Long> {

    @Query("SELECT * FROM citas WHERE mascota_id = :mascotaId")
    Flux<Cita> findByMascotaId(Long mascotaId);

    @Query("SELECT * FROM citas WHERE fecha BETWEEN :from AND :to")
    Flux<Cita> findInRange(LocalDateTime from, LocalDateTime to);
}
