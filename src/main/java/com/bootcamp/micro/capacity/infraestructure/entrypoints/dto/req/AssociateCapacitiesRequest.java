package com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.req;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class AssociateCapacitiesRequest {
    private Long bootcampId;
    private List<Long> capacityIds;

    public Long getBootcampId() {
        return bootcampId;
    }

    public void setBootcampId(Long bootcampId) {
        this.bootcampId = bootcampId;
    }

    public List<Long> getCapacityIds() {
        return capacityIds;
    }

    public void setCapacityIds(List<Long> capacityIds) {
        this.capacityIds = capacityIds;
    }
}