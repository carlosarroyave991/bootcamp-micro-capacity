package com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc;

import com.bootcamp.micro.capacity.domain.model.CapacityModel;
import com.bootcamp.micro.capacity.domain.ports.spi.CapacityBootcampPersistencePort;
import com.bootcamp.micro.capacity.domain.ports.spi.CapacityPersistencePort;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.entity.CapacityBootcampEntity;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.mapper.CapacityBootcampEntityMapper;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.mapper.CapacityEntityMapper;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.repository.CapacityBootcampRepository;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.repository.CapacityRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
public class CapacityBootcampPersistenceAdapter implements CapacityBootcampPersistencePort {
    
    private final CapacityBootcampRepository repository;
    private final CapacityRepository capacityRepository;
    private final CapacityEntityMapper mapper;

    @Override
    public Mono<Void> associateCapacitiesToBootcamp(Long bootcampId, List<Long> capacityIds) {
        return Flux.fromIterable(capacityIds)
                .map(capacityId -> new CapacityBootcampEntity(null,capacityId, bootcampId))
                .flatMap(repository::save)
                .then();
    }

    @Override
    public Flux<CapacityModel> getCapacitiesByBootcamp(Long bootcampId) {
        return repository.findCapacityIdsByBootcampId(bootcampId)
                .flatMap(capacityRepository::findById)
                .map(mapper::toModel);
    }

    @Override
    public Mono<Long> getBootcampIdByCapacity(Long capacityId) {
        return repository.findBootcampIdByCapacityId(capacityId);
    }

    @Override
    public Flux<CapacityBootcampEntity> getAllAssociations() {
        return repository.findAllAssociations();
    }
}