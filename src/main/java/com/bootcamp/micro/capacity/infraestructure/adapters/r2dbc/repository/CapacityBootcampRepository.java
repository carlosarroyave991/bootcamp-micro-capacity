package com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.repository;

import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.entity.CapacityBootcampEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface CapacityBootcampRepository extends ReactiveCrudRepository<CapacityBootcampEntity, Long> {
    @Query("SELECT DISTINCT id_bootcamp FROM capacity_bootcamp")
    Flux<Long> findDistinctBootcampIds();

    @Query("SELECT id_capacity FROM capacity_bootcamp WHERE id_bootcamp = :bootcampId")
    Flux<Long> findCapacityIdsByBootcampId(Long bootcampId);

    @Query("SELECT id_bootcamp FROM capacity_bootcamp WHERE id_capacity = :capacityId LIMIT 1")
    reactor.core.publisher.Mono<Long> findBootcampIdByCapacityId(Long capacityId);

    @Query("SELECT * FROM capacity_bootcamp")
    Flux<CapacityBootcampEntity> findAllAssociations();
}
