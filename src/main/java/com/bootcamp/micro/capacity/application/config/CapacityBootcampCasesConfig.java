package com.bootcamp.micro.capacity.application.config;

import com.bootcamp.micro.capacity.domain.ports.api.CapacityBootcampServicePort;
import com.bootcamp.micro.capacity.domain.ports.spi.CapacityBootcampPersistencePort;
import com.bootcamp.micro.capacity.domain.ports.spi.CapacityPersistencePort;
import com.bootcamp.micro.capacity.domain.usecase.CapacityBootcampUseCase;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.CapacityBootcampPersistenceAdapter;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.mapper.CapacityBootcampEntityMapper;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.mapper.CapacityEntityMapper;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.repository.CapacityBootcampRepository;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.repository.CapacityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de Spring para la inyección de dependencias de CapacityBootcamp.
 * 
 * Esta clase implementa el patrón de Arquitectura Hexagonal (Ports & Adapters)
 * configurando las dependencias entre las capas:
 * - Domain (casos de uso y puertos)
 * - Infrastructure (adaptadores y repositorios)
 * 
 * El flujo de dependencias es:
 * Controller -> ServicePort -> UseCase -> PersistencePort -> Adapter -> Repository
 */
@Configuration
@RequiredArgsConstructor
public class CapacityBootcampCasesConfig {
    
    /** Repository de Spring Data R2DBC inyectado automáticamente */
    private final CapacityBootcampRepository repository;

    /** Repository de Spring Data R2DBC inyectado automáticamente */
    private final CapacityRepository capacityRepository;
    
    /** Mapper para convertir entre entidades y modelos de dominio */
    private final CapacityEntityMapper entityMapper;
    
    /**
     * Crea el adaptador de persistencia que implementa el puerto de salida.
     * 
     * Este bean actúa como puente entre el dominio y la infraestructura,
     * convirtiendo las operaciones del dominio en operaciones de base de datos.
     * 
     * @return Implementación del puerto de persistencia
     */
    @Bean
    public CapacityBootcampPersistencePort capacityBootcampPersistencePort(){
        return new CapacityBootcampPersistenceAdapter(repository, capacityRepository,entityMapper);
    }
    
    /**
     * Crea el caso de uso que implementa el puerto de entrada.
     * 
     * Este bean contiene la lógica de negocio y orquesta las operaciones
     * del dominio utilizando el puerto de persistencia.
     * 
     * @param capacityBootcampPersistencePort Puerto de salida para operaciones de persistencia
     * @param capacityPersistencePort Puerto de salida para operaciones de capacidades
     * @param technologyPersistencePort Puerto de salida para operaciones de tecnologías
     * @return Implementación del puerto de servicio (caso de uso)
     */
    @Bean
    public CapacityBootcampServicePort capacityBootcampServicePort(CapacityBootcampPersistencePort capacityBootcampPersistencePort, CapacityPersistencePort capacityPersistencePort, com.bootcamp.micro.capacity.domain.ports.spi.TechnologyPersistencePort technologyPersistencePort){
        return new CapacityBootcampUseCase(capacityBootcampPersistencePort, capacityPersistencePort, technologyPersistencePort);
    }
}