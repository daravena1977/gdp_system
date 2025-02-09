package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "professions")
public class Profession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(unique = true)
    private String name;

    @OneToMany(mappedBy = "profession")
    private Set<EmployeeProfession> employeeProfessions = new HashSet<>();

    public Profession() {
    }

    public Profession(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<EmployeeProfession> getEmployeeProfessions() {
        return employeeProfessions;
    }

    public void setEmployeeProfessions(Set<EmployeeProfession> employeeProfessions) {        this.employeeProfessions = employeeProfessions;
    }

    public void addEmployeeProfession(EmployeeProfession employeeProfession) {
        this.employeeProfessions.add(employeeProfession);
        employeeProfession.setProfession(this);
    }
}
