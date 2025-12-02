package com.bootcamp.micro.capacity.domain.usecase;

import com.bootcamp.micro.capacity.domain.exception.ValidationException;
import com.bootcamp.micro.capacity.domain.model.*;
import com.bootcamp.micro.capacity.domain.ports.api.CapacityBootcampServicePort;
import com.bootcamp.micro.capacity.domain.ports.spi.CapacityBootcampPersistencePort;
import com.bootcamp.micro.capacity.domain.ports.spi.CapacityPersistencePort;
import com.bootcamp.micro.capacity.domain.ports.spi.TechnologyPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

import static com.bootcamp.micro.capacity.domain.exception.error.CommonErrorCode.INVALID_ID;

@RequiredArgsConstructor
public class CapacityBootcampUseCase implements CapacityBootcampServicePort {
    private final CapacityBootcampPersistencePort persistencePort;
    private final CapacityPersistencePort capacityPersistencePort;
    private final TechnologyPersistencePort technologyPersistencePort;

    @Override
    @Transactional
    public Mono<Void> associateCapacitiesToBootcamp(Long bootcampId, List<Long> capacityIds) {
        // Validar que todas las capacidades existan
        return Flux.fromIterable(capacityIds)
                .flatMap(this::validateCapacityExists)
                .then(persistencePort.associateCapacitiesToBootcamp(bootcampId, capacityIds));
    }

    private Mono<Long> validateCapacityExists(Long capacityId){
        return capacityPersistencePort.findById(capacityId)
                .switchIfEmpty(Mono.error(new ValidationException(INVALID_ID)))
                .map(CapacityModel::getId);
    }

    @Override
    public Flux<CapacityModel> getCapacitiesByBootcamp(Long bootcampId) {
        return persistencePort.getCapacitiesByBootcamp(bootcampId);
    }

    /**
     * Obtiene todas las capacidades agrupadas por bootcamp con sus tecnologías asociadas.
     * 
     * Flujo del método:
     * 1. Obtiene todas las asociaciones capacity-bootcamp de la BD
     * 2. Para cada asociación, busca los detalles de la capacidad
     * 3. Para cada capacidad, obtiene sus tecnologías
     * 4. Agrupa todas las capacidades por bootcampId
     * 5. Retorna la estructura: [{bootcampId: 1, capacities: [...]}]
     */
    @Override
    public Flux<BootcampWithCapacitiesModel> getAllCapacitiesWithTechnologies() {
        // PASO 1: Obtener todas las asociaciones de la tabla capacity_bootcamp
        return persistencePort.getAllAssociations()
                // PASO 2: Para cada asociación, transformarla en un CapacityBootcampModel completo
                .flatMap(association -> 
                        // PASO 2.1: Buscar los detalles de la capacidad (id, name)
                        capacityPersistencePort.findById(association.getCapacityId())
                                .flatMap(capacity -> 
                                        // PASO 2.2: Obtener las tecnologías de esta capacidad
                                        technologyPersistencePort.getTechnologiesByCapacity(capacity.getId())
                                                .map(tech -> new TechnologySummaryModel(tech.getId(), tech.getName()))
                                                .collectList()
                                                .onErrorReturn(List.of())
                                                .map(technologies -> new CapacityBootcampModel(
                                                        capacity.getId(),           // ID de la capacidad
                                                        capacity.getName(),         // Nombre de la capacidad
                                                        association.getBootcampId(), // ID del bootcamp (de la asociación)
                                                        technologies                // Lista de tecnologías
                                                ))
                                )
                )
                // PASO 3: Recopilar todas las capacidades en una lista para poder agruparlas
                .collectList()
                // PASO 4: Agrupar las capacidades por bootcampId y crear la estructura final
                .flatMapMany(capacities -> {
                    // PASO 4.1: Usar Java Streams para agrupar por bootcampId
                    return Flux.fromIterable(
                            capacities.stream()
                                    .collect(java.util.stream.Collectors.groupingBy(CapacityBootcampModel::getBootcampId))
                                    .entrySet() // Convertir Map a Set<Entry> para iterar
                    // PASO 4.2: Convertir cada entrada del Map en BootcampWithCapacitiesModel
                    ).map(entry -> new BootcampWithCapacitiesModel(
                            entry.getKey(),    // bootcampId (la clave del Map)
                            entry.getValue()   // List<CapacityBootcampModel> (el valor del Map)
                    ));
                });
    }

}
