package com.example.citas.service;

import com.example.citas.model.Cita;
import com.example.citas.repository.CitaRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class CitaService {

    private final CitaRepository repo;

    public CitaService(CitaRepository repo) {
        this.repo = repo;
    }

    public Flux<Cita> findAll() {
        return repo.findAll();
    }

    public Mono<Cita> findById(Long id) {
        return repo.findById(id);
    }

    public Flux<Cita> findByMascota(Long mascotaId) {
        return repo.findByMascotaId(mascotaId);
    }

    public Flux<Cita> findInRange(LocalDateTime from, LocalDateTime to) {
        return repo.findInRange(from, to);
    }

    public Mono<Cita> create(Cita c) {
        String estado = (c.estado() == null || c.estado().isBlank()) ? "PROGRAMADA" : c.estado();
        return repo.save(new Cita(null, c.mascota_id(), c.fecha(), c.motivo(), c.veterinario(), estado));
    }

    public Mono<Cita> update(Long id, Cita c) {
        return repo.findById(id)
                .flatMap(existing -> repo.save(new Cita(
                        id,
                        c.mascota_id(),
                        c.fecha(),
                        c.motivo(),
                        c.veterinario(),
                        (c.estado() == null || c.estado().isBlank()) ? existing.estado() : c.estado()
                )));
    }

    public Mono<Void> delete(Long id) {
        return repo.deleteById(id);
    }
}
