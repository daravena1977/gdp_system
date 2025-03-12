package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class EmployeeResolution {
    @EmbeddedId
    private EmployeeResolutionId id;

    @ManyToOne
    @MapsId("employeeId")
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne
    @MapsId("resolutionId")
    @JoinColumn(name = "resolution_id")
    private Resolution resolution;

    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean effect;

    public EmployeeResolution() {
    }

    public EmployeeResolution(Employee employee, Resolution resolution, LocalDate startDate, LocalDate endDate) {
        this.employee = employee;
        this.resolution = resolution;
        this.startDate = startDate;
        this.endDate = endDate;

        this.effect = true;
        this.id = new EmployeeResolutionId(employee.getId(), resolution.getId());
    }


}
