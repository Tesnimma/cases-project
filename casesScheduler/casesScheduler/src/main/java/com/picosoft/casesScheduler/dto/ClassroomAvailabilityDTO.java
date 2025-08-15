package com.picosoft.casesScheduler.dto;

import com.picosoft.casesScheduler.model.CourtCase;

import java.util.List;

public class ClassroomAvailabilityDTO {
    private String name;
    private boolean isAvailable;
    private String period;
    private List<CourtCase> cases;

    public ClassroomAvailabilityDTO() {
    }

    public ClassroomAvailabilityDTO( String name, boolean isAvailable, String period, List<CourtCase> cases) {

        this.name = name;
        this.period = period;
        this.isAvailable = isAvailable;
        this.cases = cases;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public List<CourtCase> getCases() {
        return cases;
    }

    public void setCases(List<CourtCase> cases) {
        this.cases = cases;
    }

}
