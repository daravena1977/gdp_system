package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class EmployeeProfessionId {
    private Long employeeId;
    private Long professionId;

    public EmployeeProfessionId() {
    }

    public EmployeeProfessionId(Long employeeId, Long professionId) {
        this.employeeId = employeeId;
        this.professionId = professionId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getProfessionId() {
        return professionId;
    }

    public void setProfessionId(Long professionId) {
        this.professionId = professionId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeProfessionId that = (EmployeeProfessionId) o;
        return Objects.equals(employeeId, that.employeeId) && Objects.equals(professionId, that.professionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId, professionId);
    }
}
