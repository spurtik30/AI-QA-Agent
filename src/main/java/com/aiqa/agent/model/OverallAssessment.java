package com.aiqa.agent.model;

public class OverallAssessment {

    public int getTotalAcceptanceCriteria() {
        return totalAcceptanceCriteria;
    }

    public void setTotalAcceptanceCriteria(int totalAcceptanceCriteria) {
        this.totalAcceptanceCriteria = totalAcceptanceCriteria;
    }

    public int getClearAcceptanceCriteria() {
        return clearAcceptanceCriteria;
    }

    public void setClearAcceptanceCriteria(int clearAcceptanceCriteria) {
        this.clearAcceptanceCriteria = clearAcceptanceCriteria;
    }

    public int getCriteriaNeedingClarification() {
        return criteriaNeedingClarification;
    }

    public void setCriteriaNeedingClarification(int criteriaNeedingClarification) {
        this.criteriaNeedingClarification = criteriaNeedingClarification;
    }

    public int getAdequatelyCoveredCriteria() {
        return adequatelyCoveredCriteria;
    }

    public void setAdequatelyCoveredCriteria(int adequatelyCoveredCriteria) {
        this.adequatelyCoveredCriteria = adequatelyCoveredCriteria;
    }

    public int getCriteriaRequiringMoreScenarios() {
        return criteriaRequiringMoreScenarios;
    }

    public void setCriteriaRequiringMoreScenarios(int criteriaRequiringMoreScenarios) {
        this.criteriaRequiringMoreScenarios = criteriaRequiringMoreScenarios;
    }

    public int getTotalDerivedScenarios() {
        return totalDerivedScenarios;
    }

    public void setTotalDerivedScenarios(int totalDerivedScenarios) {
        this.totalDerivedScenarios = totalDerivedScenarios;
    }

    public int getValidScenarios() {
        return validScenarios;
    }

    public void setValidScenarios(int validScenarios) {
        this.validScenarios = validScenarios;
    }

    public int getScenariosNeedingClarification() {
        return scenariosNeedingClarification;
    }

    public void setScenariosNeedingClarification(int scenariosNeedingClarification) {
        this.scenariosNeedingClarification = scenariosNeedingClarification;
    }

    public String getQualityStatus() {
        return qualityStatus;
    }

    public void setQualityStatus(String qualityStatus) {
        this.qualityStatus = qualityStatus;
    }

    private int totalAcceptanceCriteria;
    private int clearAcceptanceCriteria;
    private int criteriaNeedingClarification;
    private int adequatelyCoveredCriteria;
    private int criteriaRequiringMoreScenarios;
    private int totalDerivedScenarios;
    private int validScenarios;
    private int scenariosNeedingClarification;
    private String qualityStatus;
}
