package com.bootcamp.micro.capacity.infraestructure.config.document;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.parameters.RequestBody;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Capacity API", version = "1.0", description = "API para gestión de capacidades y tecnologías"))
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }

    @Bean
    public OpenApiCustomizer openApiCustomizer() {
        return openApi -> {
            // Capacity endpoints
            openApi.path("/api/capacity", new PathItem()
                    .post(new Operation()
                            .summary("Registrar nueva capacidad")
                            .requestBody(new RequestBody()
                                    .content(new Content()
                                            .addMediaType("application/json", 
                                                    new MediaType().schema(new Schema<>()
                                                            .type("object")
                                                            .addProperty("name", new Schema<>().type("string").example("Backend Development"))
                                                            .addProperty("description", new Schema<>().type("string").example("Capacidad para desarrollo de aplicaciones backend"))))))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Capacidad creada exitosamente")
                                            .content(new Content()
                                                    .addMediaType("application/json", 
                                                            new MediaType().schema(new Schema<>()
                                                                    .type("object")
                                                                    .addProperty("id", new Schema<>().type("integer").example(1))
                                                                    .addProperty("name", new Schema<>().type("string").example("Backend Development"))
                                                                    .addProperty("description", new Schema<>().type("string").example("Capacidad para desarrollo de aplicaciones backend"))))))
                                    .addApiResponse("400", new ApiResponse().description("Datos inválidos"))
                                    .addApiResponse("409", new ApiResponse().description("Capacidad ya existe")))));

            openApi.path("/api/capacity/{id}/technologies", new PathItem()
                    .post(new Operation()
                            .summary("Asociar tecnologías a una capacidad")
                            .addParametersItem(new Parameter()
                                    .name("id")
                                    .in("path")
                                    .required(true)
                                    .schema(new Schema<>().type("integer").example(1)))
                            .requestBody(new RequestBody()
                                    .content(new Content()
                                            .addMediaType("application/json", 
                                                    new MediaType().schema(new Schema<>()
                                                            .type("object")
                                                            .addProperty("technologyIds", new Schema<>()
                                                                    .type("array")
                                                                    .items(new Schema<>().type("integer"))
                                                                    .example("[1, 2, 3, 4, 5]"))))))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse().description("Tecnologías asociadas exitosamente"))
                                    .addApiResponse("400", new ApiResponse().description("Validación fallida (mínimo 3, máximo 20, sin duplicados)"))
                                    .addApiResponse("404", new ApiResponse().description("Capacidad no encontrada"))))
                    .get(new Operation()
                            .summary("Obtener tecnologías de una capacidad")
                            .addParametersItem(new Parameter()
                                    .name("id")
                                    .in("path")
                                    .required(true)
                                    .schema(new Schema<>().type("integer").example(1)))
                            .responses(new ApiResponses()
                                    .addApiResponse("200", new ApiResponse()
                                            .description("Lista de IDs de tecnologías")
                                            .content(new Content()
                                                    .addMediaType("application/json", 
                                                            new MediaType().schema(new Schema<>()
                                                                    .type("array")
                                                                    .items(new Schema<>().type("integer"))
                                                                    .example("[1, 2, 3, 4, 5]")))))
                                    .addApiResponse("404", new ApiResponse().description("Capacidad no encontrada")))));
        };
    }
}