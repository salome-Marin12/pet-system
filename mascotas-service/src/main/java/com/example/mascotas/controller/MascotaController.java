package com.example.mascotas.controller;

import com.example.mascotas.model.Mascota;
import com.example.mascotas.service.MascotaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {

    private final MascotaService service;

    public MascotaController(MascotaService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Mascota> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Mascota> byId(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/especie/{especie}")
    public Flux<Mascota> byEspecie(@PathVariable String especie) {
        return service.findByEspecie(especie);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Mascota> create(@Valid @RequestBody Mascota m) {
        return service.create(m);
    }

    @PutMapping("/{id}")
    public Mono<Mascota> update(@PathVariable Long id, @Valid @RequestBody Mascota m) {
        return service.update(id, m);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.delete(id);
    }
}
