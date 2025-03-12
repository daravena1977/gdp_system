package com.aravena.dotcontrol.domain.entities;

import com.aravena.dotcontrol.util.enums.LegalQuality;
import com.aravena.dotcontrol.util.enums.PerformanceQuality;
import com.aravena.dotcontrol.util.enums.Tier;
import jakarta.persistence.Entity;

@Entity
public class ExecutivePosition extends Position{
    private Boolean thirdLevel;
    private Boolean utmostTrust;

    public ExecutivePosition() {
    }

    public ExecutivePosition(JobTitle jobTitle, Grade grade, LegalQuality legalQuality, PerformanceQuality performanceQuality, Department department, Boolean thirdLevel, Boolean utmostTrust) {
        super(jobTitle, grade, legalQuality, performanceQuality, department);
        this.thirdLevel = thirdLevel;
        this.utmostTrust = utmostTrust;

        setTier(Tier.DIRECTIVO);
    }

    public Boolean getThirdLevel() {
        return thirdLevel;
    }

    public void setThirdLevel(Boolean thirdLevel) {
        this.thirdLevel = thirdLevel;
    }

    public Boolean getUtmostTrust() {
        return utmostTrust;
    }

    public void setUtmostTrust(Boolean utmostTrust) {
        this.utmostTrust = utmostTrust;
    }
}
