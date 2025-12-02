package com.bootcamp.micro.capacity.domain.ports.spi;

import com.bootcamp.micro.capacity.domain.model.CapacityModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CapacityPersistencePort {
    Mono<CapacityModel> save(CapacityModel capacity);
    Mono<CapacityModel> findById(Long id);
    Mono<Boolean> existsById(Long id);
    Flux<CapacityModel> findAll();
    Mono<CapacityModel> findByName(String name);
    Flux<CapacityModel> findAllPaged(int page, int size, String sortBy, String sortDir);
    Mono<Long> count();
}
