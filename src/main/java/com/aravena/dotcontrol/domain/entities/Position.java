package com.aravena.dotcontrol.domain.entities;

import com.aravena.dotcontrol.util.enums.LegalQuality;
import com.aravena.dotcontrol.util.enums.PerformanceQuality;
import com.aravena.dotcontrol.util.enums.Tier;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "positions")
public class Position {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "job_title_id")
    private JobTitle jobTitle;

    @Enumerated(EnumType.STRING)
    private Tier tier;

    @ManyToOne
    @JoinColumn(name = "grade_id")
    private Grade grade;

    @Enumerated(EnumType.STRING)
    private LegalQuality legalQuality;

    @Enumerated(EnumType.STRING)
    private PerformanceQuality performanceQuality;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @OneToMany(mappedBy = "currentPosition")
    private List<Employee> employees = new ArrayList<>();

    public Position() {
    }

    public Position(JobTitle jobTitle, Tier tier, Grade grade, LegalQuality legalQuality,
                    PerformanceQuality performanceQuality, Department department) {
        this.jobTitle = jobTitle;
        this.tier = tier;
        this.grade = grade;
        this.legalQuality = legalQuality;
        this.performanceQuality = performanceQuality;
        this.department = department;
    }

    public Position(JobTitle jobTitle, Grade grade, LegalQuality legalQuality, PerformanceQuality performanceQuality, Department department) {
        this.jobTitle = jobTitle;
        this.grade = grade;
        this.legalQuality = legalQuality;
        this.performanceQuality = performanceQuality;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public JobTitle getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(JobTitle jobTitle) {
        this.jobTitle = jobTitle;
    }

    public Tier getTier() {
        return tier;
    }

    public void setTier(Tier tier) {
        this.tier = tier;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public LegalQuality getLegalQuality() {
        return legalQuality;
    }

    public void setLegalQuality(LegalQuality legalQuality) {
        this.legalQuality = legalQuality;
    }

    public PerformanceQuality getPerformanceQuality() {
        return performanceQuality;
    }

    public void setPerformanceQuality(PerformanceQuality performanceQuality) {
        this.performanceQuality = performanceQuality;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        employee.setCurrentPosition(this);
    }
}
