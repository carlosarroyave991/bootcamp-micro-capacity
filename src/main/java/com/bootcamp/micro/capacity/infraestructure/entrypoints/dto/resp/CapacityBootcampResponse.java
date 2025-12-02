package com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class CapacityBootcampResponse {
    private Long id;
    private String name;
    private Long bootcampId;
    private List<TechnologySummaryResponse> technologies;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getBootcampId() {
        return bootcampId;
    }

    public void setBootcampId(Long bootcampId) {
        this.bootcampId = bootcampId;
    }

    public List<TechnologySummaryResponse> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<TechnologySummaryResponse> technologies) {
        this.technologies = technologies;
    }
}