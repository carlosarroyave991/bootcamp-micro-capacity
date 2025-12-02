package com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc;

import com.bootcamp.micro.capacity.domain.model.CapacityModel;
import com.bootcamp.micro.capacity.domain.ports.spi.CapacityPersistencePort;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.mapper.CapacityEntityMapper;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.repository.CapacityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class CapacityPersistenceAdapter implements CapacityPersistencePort {
    
    private final CapacityRepository repository;
    private final CapacityEntityMapper mapper;

    @Override
    public Mono<CapacityModel> save(CapacityModel capacity) {
        return repository.save(mapper.toEntity(capacity))
                .map(mapper::toModel);
    }

    @Override
    public Mono<CapacityModel> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toModel);
    }

    @Override
    public Mono<CapacityModel> findByName(String name) {
        return repository.findByName(name)
                .map(mapper::toModel);
    }

    @Override
    public Mono<Boolean> existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public Flux<CapacityModel> findAll() {
        return repository.findAll()
                .map(mapper::toModel);
    }

    @Override
    public Flux<CapacityModel> findAllPaged(int page, int size, String sortBy, String sortDir) {
        Sort.Direction direction = "desc".equalsIgnoreCase(sortDir) ? Sort.Direction.DESC : Sort.Direction.ASC;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(direction, sortBy));
        return repository.findAllBy(pageRequest)
                .map(mapper::toModel);
    }

    @Override
    public Mono<Long> count() {
        return repository.count();
    }
}