package com.picosoft.casesScheduler.model;

import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

@Entity
@Table
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String courtName;

    @ManyToOne
    @JoinColumn(name = "court_id")
    private Court court;

    private Integer sortOrder;

    @OneToMany(mappedBy = "classroom", cascade = CascadeType.ALL)
    private List<Appointment> appointments = new ArrayList<>();

    public Classroom() {}

    public Classroom(String name, String courtName) {
        this.name = name;
        this.courtName = courtName;
        this.appointments = new ArrayList<>();
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCourtName() { return courtName; }
    public void setCourtName(String courtName) { this.courtName = courtName; }

    public Court getCourt() { return court; }
    public void setCourt(Court court) { this.court = court; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }

    public List<Appointment> getAppointments() { return appointments; }
    public void setAppointments(List<Appointment> appointments) { this.appointments = appointments; }
}
