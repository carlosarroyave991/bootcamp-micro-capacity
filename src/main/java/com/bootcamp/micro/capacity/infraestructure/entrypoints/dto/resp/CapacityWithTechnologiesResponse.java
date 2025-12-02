package com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
public class CapacityWithTechnologiesResponse {
    private Long id;
    private String name;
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

    public List<TechnologySummaryResponse> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<TechnologySummaryResponse> technologies) {
        this.technologies = technologies;
    }
}