package com.aiqa.agent.demo;

import com.aiqa.agent.model.AcceptanceCriterion;
import com.aiqa.agent.model.RequirementAnalysis;
import com.fasterxml.jackson.databind.ObjectMapper;

public class RequirementAnalysisMapperDemo {

    public static void main(String[] args) {

        ObjectMapper objectMapper = new ObjectMapper();
        String jsonResponse = """
        {
          "requirementSummary": "Users can register with valid details.",
          "overallStatus": "CLEAR",
          "acceptanceCriteria": [
            {
              "criterionId": "AC-001",
              "description": "User can register with valid details.",
              "clarityStatus": "CLEAR",
              "derivedScenarioIds": ["TC-001"],
              "assessment": "ADEQUATELY_COVERED",
              "assessmentExplanation": "The registration requirement is clear."
            },
            {
              "criterionId": "AC-002",
              "description": "User receives confirmation after registration.",
              "clarityStatus": "CLEAR",
              "derivedScenarioIds": ["TC-002"],
              "assessment": "ADEQUATELY_COVERED",
              "assessmentExplanation": "The expected confirmation is specified."
            }
          ]
        }
        """;
        try {
            RequirementAnalysis analysis = objectMapper.readValue(jsonResponse, RequirementAnalysis.class);
            System.out.println("Requirement Summary: " + analysis.getRequirementSummary());
            System.out.println("Overall Status: " + analysis.getOverallStatus());
            System.out.println("Overall Status: " + analysis.getAcceptanceCriteria().size());
            // Retrieve the first acceptance criterion
            AcceptanceCriterion firstCriterion =
                    analysis.getAcceptanceCriteria().get(0);

// Print its details
            System.out.println("First Criterion ID: " +
                    firstCriterion.getCriterionId());

            System.out.println("First Criterion Description: " +
                    firstCriterion.getDescription());
        } catch (java.io.IOException e) {
            System.out.println("Total Acceptance Criteria: " + e.getMessage());
        }

    }
}
