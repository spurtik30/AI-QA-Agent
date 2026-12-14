package com.aiqa.agent.model;

public class DerivedScenario {

    public String getScenarioId() {
        return scenarioId;
    }

    public void setScenarioId(String scenarioId) {
        this.scenarioId = scenarioId;
    }

    public String getAcceptanceCriterionId() {
        return acceptanceCriterionId;
    }

    public void setAcceptanceCriterionId(String acceptanceCriterionId) {
        this.acceptanceCriterionId = acceptanceCriterionId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getScenarioType() {
        return scenarioType;
    }

    public void setScenarioType(String scenarioType) {
        this.scenarioType = scenarioType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getExpectedResult() {
        return expectedResult;
    }

    public void setExpectedResult(String expectedResult) {
        this.expectedResult = expectedResult;
    }

    public String getScenarioStatus() {
        return scenarioStatus;
    }

    public void setScenarioStatus(String scenarioStatus) {
        this.scenarioStatus = scenarioStatus;
    }

    private String scenarioId;
    private String acceptanceCriterionId;
    private String title;
    private String scenarioType;
    private String description;
    private String expectedResult;
    private String scenarioStatus;
}
