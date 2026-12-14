package com.aiqa.agent.model;

import java.util.List;

public class AcceptanceCriterion {

    public String getCriterionId() {
        return criterionId;
    }

    public void setCriterionId(String criterionId) {
        this.criterionId = criterionId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getClarityStatus() {
        return clarityStatus;
    }

    public void setClarityStatus(String clarityStatus) {
        this.clarityStatus = clarityStatus;
    }

    public List<String> getDerivedScenarioIds() {
        return derivedScenarioIds;
    }

    public void setDerivedScenarioIds(List<String> derivedScenarioIds) {
        this.derivedScenarioIds = derivedScenarioIds;
    }

    public String getAssessment() {
        return assessment;
    }

    public void setAssessment(String assessment) {
        this.assessment = assessment;
    }

    public String getAssessmentExplanation() {
        return assessmentExplanation;
    }

    public void setAssessmentExplanation(String assessmentExplanation) {
        this.assessmentExplanation = assessmentExplanation;
    }

    private String criterionId;
    private String description;
    private String clarityStatus;
    private List<String> derivedScenarioIds;
    private String assessment;
    private String assessmentExplanation;
}
