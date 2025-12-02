package com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.mapper;

import com.bootcamp.micro.capacity.domain.model.CapacityBootcampModel;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.entity.CapacityBootcampEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CapacityBootcampEntityMapper {
    CapacityBootcampModel toModel(CapacityBootcampEntity entity);

    @InheritInverseConfiguration
    CapacityBootcampEntity toEntity(CapacityBootcampModel model);
}