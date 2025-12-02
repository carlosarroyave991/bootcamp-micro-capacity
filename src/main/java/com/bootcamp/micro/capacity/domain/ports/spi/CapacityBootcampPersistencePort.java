package com.bootcamp.micro.capacity.domain.ports.spi;

import com.bootcamp.micro.capacity.domain.model.BootcampModel;
import com.bootcamp.micro.capacity.domain.model.CapacityModel;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.entity.CapacityBootcampEntity;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CapacityBootcampPersistencePort {
    Mono<Void> associateCapacitiesToBootcamp(Long bootcampId, List<Long> capacityIds);
    Flux<CapacityModel> getCapacitiesByBootcamp(Long bootcampId);
    Mono<Long> getBootcampIdByCapacity(Long capacityId);
    Flux<CapacityBootcampEntity> getAllAssociations();
}
