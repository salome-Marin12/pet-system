package com.example.mascotas.controller;

import com.example.mascotas.model.Mascota;
import com.example.mascotas.repository.MascotaRepository;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/mascotas")
public class MascotaController {

    private final MascotaRepository repository;

    public MascotaController(MascotaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public Flux<Mascota> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Mono<Mascota> crear(@RequestBody Mascota mascota) {
        return repository.save(mascota);
    }

    @PutMapping("/{id}")
    public Mono<Mascota> actualizar(@PathVariable Long id, @RequestBody Mascota mascota) {
        return repository.findById(id)
                .flatMap(m -> {
                    Mascota actualizada = new Mascota(
                            id,
                            mascota.nombre(),
                            mascota.especie(),
                            mascota.raza(),
                            mascota.fechaNacimiento(),   // ✅ corregido
                            mascota.dueno_nombre(),       // ✅ corregido
                            mascota.dueno_telefono(),     // ✅ corregido
                            mascota.created_at()          // ✅ corregido
                    );
                    return repository.save(actualizada);
                });
    }
}
