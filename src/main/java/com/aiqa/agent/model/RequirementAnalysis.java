package com.aiqa.agent.model;

import java.util.List;

public class RequirementAnalysis {

    private String requirementSummary;
    private String overallStatus;
    private List<AcceptanceCriterion> acceptanceCriteria;
    private List<DerivedScenario> derivedScenarios;
    private List<Finding> findings;
    private List<String> missingInformation;
    private List<String> recommendations;
    private OverallAssessment overallAssessment;

    public String getRequirementSummary() {
        return requirementSummary;
    }

    public void setRequirementSummary(String requirementSummary) {
        this.requirementSummary = requirementSummary;
    }

    public String getOverallStatus() {
        return overallStatus;
    }

    public void setOverallStatus(String overallStatus) {
        this.overallStatus = overallStatus;
    }

    public List<AcceptanceCriterion> getAcceptanceCriteria() {
        return acceptanceCriteria;
    }

    public void setAcceptanceCriteria(List<AcceptanceCriterion> acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public List<DerivedScenario> getDerivedScenarios() {
        return derivedScenarios;
    }

    public void setDerivedScenarios(List<DerivedScenario> derivedScenarios) {
        this.derivedScenarios = derivedScenarios;
    }

    public List<Finding> getFindings() {
        return findings;
    }

    public void setFindings(List<Finding> findings) {
        this.findings = findings;
    }

    public List<String> getMissingInformation() {
        return missingInformation;
    }

    public void setMissingInformation(List<String> missingInformation) {
        this.missingInformation = missingInformation;
    }

    public List<String> getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(List<String> recommendations) {
        this.recommendations = recommendations;
    }

    public OverallAssessment getOverallAssessment() {
        return overallAssessment;
    }

    public void setOverallAssessment(OverallAssessment overallAssessment) {
        this.overallAssessment = overallAssessment;
    }
}
