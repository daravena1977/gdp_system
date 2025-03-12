package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class EmployeeResolutionId {
    private Long employeeId;
    private Long resolutionId;

    public EmployeeResolutionId() {
    }

    public EmployeeResolutionId(Long employeeId, Long resolutionId) {
        this.employeeId = employeeId;
        this.resolutionId = resolutionId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getResolutionId() {
        return resolutionId;
    }

    public void setResolutionId(Long resolutionId) {
        this.resolutionId = resolutionId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeResolutionId that = (EmployeeResolutionId) o;
        return Objects.equals(employeeId, that.employeeId) && Objects.equals(resolutionId, that.resolutionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId, resolutionId);
    }
}
