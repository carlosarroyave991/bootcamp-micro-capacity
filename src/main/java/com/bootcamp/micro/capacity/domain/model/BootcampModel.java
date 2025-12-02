package com.bootcamp.micro.capacity.domain.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class BootcampModel {
    private Long id;
    private String name;
    private String description;
    private LocalDate releaseDate;
    private String courseDuration;

    private List<CapacitySummaryModel> capacitySummaryModelList;

    public List<CapacitySummaryModel> getCapacitySummaryModelList() {
        return capacitySummaryModelList;
    }

    public void setCapacitySummaryModelList(List<CapacitySummaryModel> capacitySummaryModelList) {
        this.capacitySummaryModelList = capacitySummaryModelList;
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

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getCourseDuration() {
        return courseDuration;
    }

    public void setCourseDuration(String courseDuration) {
        this.courseDuration = courseDuration;
    }
}
