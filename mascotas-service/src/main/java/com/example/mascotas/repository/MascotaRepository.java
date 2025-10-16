package com.example.mascotas.repository;

import com.example.mascotas.model.Mascota;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface MascotaRepository extends ReactiveCrudRepository<Mascota, Long> {

    @Query("SELECT * FROM mascotas WHERE especie = :especie")
    Flux<Mascota> findByEspecie(String especie);
}
