package com.bootcamp.micro.capacity.infraestructure.entrypoints;

import com.bootcamp.micro.capacity.infraestructure.entrypoints.handler.CapacityHandlerImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class CapacityRouterRest {

    @Bean
    public RouterFunction<ServerResponse> capacityRoutes(CapacityHandlerImpl handler) {
        return RouterFunctions.route()
                .POST("/api/capacity", accept(MediaType.APPLICATION_JSON), handler::registerCapacity)
                .POST("/api/capacity/{id}/technologies", accept(MediaType.APPLICATION_JSON), handler::associateTechnologies)
                .GET("/api/capacity/{id}/technologies", accept(MediaType.APPLICATION_JSON), handler::getTechnologiesByCapacity)
                .GET("/api/capacities", accept(MediaType.APPLICATION_JSON), handler::getCapacitiesWithTechnologies)
                .build();
    }
}