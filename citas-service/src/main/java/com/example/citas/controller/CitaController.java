package com.example.citas.controller;

import com.example.citas.model.Cita;
import com.example.citas.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/citas")
public class CitaController {

    private final CitaService service;

    public CitaController(CitaService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Cita> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Cita> byId(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/mascota/{mascotaId}")
    public Flux<Cita> byMascota(@PathVariable Long mascotaId) {
        return service.findByMascota(mascotaId);
    }

    @GetMapping("/rango")
    public Flux<Cita> inRange(@RequestParam("from")
                              @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
                              @RequestParam("to")
                              @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return service.findInRange(from, to);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Cita> create(@Valid @RequestBody Cita c) {
        return service.create(c);
    }

    @PutMapping("/{id}")
    public Mono<Cita> update(@PathVariable Long id, @Valid @RequestBody Cita c) {
        return service.update(id, c);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return service.delete(id);
    }
}
