package com.bootcamp.micro.capacity.infraestructure.entrypoints;

import com.bootcamp.micro.capacity.infraestructure.entrypoints.handler.CapacityBootcampHandlerImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class CapacityBootcampRouterRest {

    @Bean
    public RouterFunction<ServerResponse> capacityBootcampRoutes(CapacityBootcampHandlerImpl handler) {
        return RouterFunctions.route()
                .POST("/api/capacities/associate", accept(MediaType.APPLICATION_JSON), handler::associateCapacitiesToBootcamp)
                .GET("/api/capacities/bootcamp/{bootcampId}", accept(MediaType.APPLICATION_JSON), handler::getCapacitiesByBootcamp)
                .GET("/api/capacities/all", accept(MediaType.APPLICATION_JSON), handler::getAllCapacitiesWithTechnologies)
                .build();
    }
}