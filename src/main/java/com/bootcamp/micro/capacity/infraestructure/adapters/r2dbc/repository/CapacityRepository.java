package com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.repository;

import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.entity.CapacityEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CapacityRepository extends ReactiveCrudRepository<CapacityEntity, Long> {
    Mono<CapacityEntity> findByName(String name);
    Flux<CapacityEntity> findAllBy(Pageable pageable);
}