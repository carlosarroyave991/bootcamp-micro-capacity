package com.bootcamp.micro.capacity.domain.ports.spi;

import com.bootcamp.micro.capacity.domain.model.TechnologyModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;

public interface TechnologyPersistencePort {
    Mono<Void> associateTechnologiesToCapacity(Long capacityId, List<Long> technologyIds);
    Flux<TechnologyModel> getTechnologiesByCapacity(Long capacityId);
}