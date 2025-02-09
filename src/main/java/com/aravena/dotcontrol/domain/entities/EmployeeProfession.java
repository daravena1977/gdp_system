package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

@Entity
public class EmployeeProfession {
    @EmbeddedId
    private EmployeeProfessionId id;

    @ManyToOne
    @MapsId("employeeId")
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne
    @MapsId("professionId")
    @JoinColumn(name = "profession_id")
    private Profession profession;

    private LocalDate dateTitle;

    @ManyToOne
    @JoinColumn(name = "academic_institution_id")
    private AcademicInstitution academicInstitution;

    public EmployeeProfession() {
    }

    public EmployeeProfession(Employee employee, Profession profession, LocalDate dateTitle,
                              AcademicInstitution academicInstitution) {
        this.employee = employee;
        this.profession = profession;
        this.dateTitle = dateTitle;
        this.academicInstitution = academicInstitution;

        this.id = new EmployeeProfessionId(employee.getId(), profession.getId());
    }

    public EmployeeProfessionId getId() {
        return id;
    }

    public void setId(EmployeeProfessionId id) {
        this.id = id;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Profession getProfession() {
        return profession;
    }

    public void setProfession(Profession profession) {
        this.profession = profession;
    }

    public LocalDate getDateTitle() {
        return dateTitle;
    }

    public void setDateTitle(LocalDate dateTitle) {
        this.dateTitle = dateTitle;
    }

    public AcademicInstitution getAcademicInstitution() {
        return academicInstitution;
    }

    public void setAcademicInstitution(AcademicInstitution academicInstitution) {
        this.academicInstitution = academicInstitution;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeProfession that = (EmployeeProfession) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
