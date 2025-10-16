package com.example.mascotas.service;

import com.example.mascotas.model.Mascota;
import com.example.mascotas.repository.MascotaRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class MascotaService {

    private final MascotaRepository repo;

    public MascotaService(MascotaRepository repo) {
        this.repo = repo;
    }

    public Flux<Mascota> findAll() {
        return repo.findAll();
    }

    public Mono<Mascota> findById(Long id) {
        return repo.findById(id);
    }

    public Flux<Mascota> findByEspecie(String especie) {
        return repo.findByEspecie(especie);
    }

    public Mono<Mascota> create(Mascota m) {
        return repo.save(new Mascota(null, m.nombre(), m.especie(), m.raza(), m.fecha_nacimiento(), m.duenio_nombre(), m.duenio_telefono()));
    }

    public Mono<Mascota> update(Long id, Mascota m) {
        return repo.findById(id)
                .flatMap(existing -> repo.save(new Mascota(
                        id,
                        m.nombre(),
                        m.especie(),
                        m.raza(),
                        m.fecha_nacimiento(),
                        m.duenio_nombre(),
                        m.duenio_telefono()
                )));
    }

    public Mono<Void> delete(Long id) {
        return repo.deleteById(id);
    }
}
