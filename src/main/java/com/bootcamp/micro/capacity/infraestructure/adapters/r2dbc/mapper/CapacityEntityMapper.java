package com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.mapper;

import com.bootcamp.micro.capacity.domain.model.CapacityModel;
import com.bootcamp.micro.capacity.infraestructure.adapters.r2dbc.entity.CapacityEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CapacityEntityMapper {
    CapacityModel toModel(CapacityEntity entity);

    @InheritInverseConfiguration
    CapacityEntity toEntity(CapacityModel model);
}
