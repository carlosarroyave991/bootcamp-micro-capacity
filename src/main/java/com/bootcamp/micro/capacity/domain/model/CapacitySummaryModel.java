package com.bootcamp.micro.capacity.domain.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class CapacitySummaryModel {
    private Long id;
    private String name;
    private String description;

    private List<TechnologySummaryModel> technologySummaryModelList;

    public List<TechnologySummaryModel> getTechnologySummaryModelList() {
        return technologySummaryModelList;
    }

    public void setTechnologySummaryModelList(List<TechnologySummaryModel> technologySummaryModelList) {
        this.technologySummaryModelList = technologySummaryModelList;
    }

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
