package com.example.mascotas.service;

import com.example.mascotas.model.Mascota;
import com.example.mascotas.repository.MascotaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class MascotaService {

    private final MascotaRepository repository;

    public MascotaService(MascotaRepository repository) {
        this.repository = repository;
    }

    public Flux<Mascota> listar() {
        return repository.findAll();
    }

    public Mono<Mascota> crear(Mascota m) {
        // si no te mandan createdAt, puedes asignarlo aquí
        LocalDateTime ts = (m.created_at() != null) ? m.created_at() : LocalDateTime.now();
        Mascota nueva = new Mascota(
                null,
                m.nombre(),
                m.especie(),
                m.raza(),
                m.fechaNacimiento(),   // ✅ camelCase
                m.dueno_nombre(),       // ✅ camelCase
                m.dueno_telefono(),     // ✅ camelCase
                ts
        );
        return repository.save(nueva);
    }

    public Mono<Mascota> actualizar(Long id, Mascota m) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Mascota no encontrada")))
                .flatMap(old -> {
                    Mascota actualizada = new Mascota(
                            id,
                            m.nombre(),
                            m.especie(),
                            m.raza(),
                            m.fechaNacimiento(),   // ✅ camelCase
                            m.dueno_nombre(),       // ✅ camelCase
                            m.dueno_telefono(),     // ✅ camelCase
                            m.created_at() != null ? m.created_at() : old.created_at()
                    );
                    return repository.save(actualizada);
                });
    }

    public Mono<Void> eliminar(Long id) {
        return repository.deleteById(id);
    }
}
