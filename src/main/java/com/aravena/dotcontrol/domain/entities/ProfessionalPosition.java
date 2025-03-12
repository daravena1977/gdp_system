package com.aravena.dotcontrol.domain.entities;

import com.aravena.dotcontrol.util.enums.LegalQuality;
import com.aravena.dotcontrol.util.enums.PerformanceQuality;
import com.aravena.dotcontrol.util.enums.Tier;
import jakarta.persistence.Entity;

@Entity
public class ProfessionalPosition extends Position{
    private Boolean executiveFunction;

    public ProfessionalPosition() {
    }

    public ProfessionalPosition(JobTitle jobTitle, Grade grade, LegalQuality legalQuality, PerformanceQuality performanceQuality, Department department, Boolean executiveFunction) {
        super(jobTitle, grade, legalQuality, performanceQuality, department);
        this.executiveFunction = executiveFunction;

        setTier(Tier.PROFESIONAL);
    }

    public Boolean getExecutiveFunction() {
        return executiveFunction;
    }

    public void setExecutiveFunction(Boolean executiveFunction) {
        this.executiveFunction = executiveFunction;
    }
}
