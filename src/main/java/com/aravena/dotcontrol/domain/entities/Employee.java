package com.aravena.dotcontrol.domain.entities;

import com.aravena.dotcontrol.util.enums.Gender;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Employee extends Person{
    private LocalDate timeInGrade;
    private LocalDate timeInPosition;
    private LocalDate timeInService;
    private LocalDate timeInAdministration;
    private LocalDate contractEndDate;

    private Boolean assignmentProfessional;

    @OneToMany(mappedBy = "employee")
    private Set<EmployeeProfession> employeeProfessions = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "current_position_id")
    private Position currentPosition;

    public Employee() {
    }

    public Employee(Integer run, String dv, String name, String lastName, String maternalSurname, LocalDate birthDate, String address, Gender gender, LocalDate timeInGrade, LocalDate timeInPosition, LocalDate timeInService, LocalDate timeInAdministration, LocalDate contractEndDate, Position currentPosition) {
        super(run, dv, name, lastName, maternalSurname, birthDate, address, gender);
        this.timeInGrade = timeInGrade;
        this.timeInPosition = timeInPosition;
        this.timeInService = timeInService;
        this.timeInAdministration = timeInAdministration;
        this.contractEndDate = contractEndDate;
        this.currentPosition = currentPosition;
    }

    public LocalDate getTimeInGrade() {
        return timeInGrade;
    }

    public void setTimeInGrade(LocalDate timeInGrade) {
        this.timeInGrade = timeInGrade;
    }

    public LocalDate getTimeInPosition() {
        return timeInPosition;
    }

    public void setTimeInPosition(LocalDate timeInPosition) {
        this.timeInPosition = timeInPosition;
    }

    public LocalDate getTimeInService() {
        return timeInService;
    }

    public void setTimeInService(LocalDate timeInService) {
        this.timeInService = timeInService;
    }

    public LocalDate getTimeInAdministration() {
        return timeInAdministration;
    }

    public void setTimeInAdministration(LocalDate timeInAdministration) {
        this.timeInAdministration = timeInAdministration;
    }

    public LocalDate getContractEndDate() {
        return contractEndDate;
    }

    public void setContractEndDate(LocalDate contractEndDate) {
        this.contractEndDate = contractEndDate;
    }

    public Set<EmployeeProfession> getEmployeeProfessions() {
        return employeeProfessions;
    }

    public void setEmployeeProfessions(Set<EmployeeProfession> employeeProfessions) {
        this.employeeProfessions = employeeProfessions;
    }

    public Position getCurrentPosition() {
        return currentPosition;
    }

    public void setCurrentPosition(Position currentPosition) {
        this.currentPosition = currentPosition;
    }
}
