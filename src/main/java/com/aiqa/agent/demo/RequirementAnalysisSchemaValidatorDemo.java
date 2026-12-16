package com.aiqa.agent.demo;

import com.aiqa.agent.validator.RequirementAnalysisSchemaValidator;

public class RequirementAnalysisSchemaValidatorDemo {

    public static void main(String[] args) {
        RequirementAnalysisSchemaValidator validator = new RequirementAnalysisSchemaValidator();
        String validJson = """
                {
                  "requirementSummary": "Users can register with valid details.",
                  "overallStatus": "CLEAR",
                  "acceptanceCriteria": [],
                  "derivedScenarios": [],
                  "findings": [],
                  "missingInformation": [],
                  "recommendations": [],
                  "overallAssessment": {
                    "totalAcceptanceCriteria": 0,
                    "clearAcceptanceCriteria": 0,
                    "criteriaNeedingClarification": 0,
                    "adequatelyCoveredCriteria": 0,
                    "criteriaRequiringMoreScenarios": 0,
                    "totalDerivedScenarios": 0,
                    "validScenarios": 0,
                    "scenariosNeedingClarification": 0,
                    "qualityStatus": "GOOD"
                  }
                }
                """;

// Validate the sample JSON
        try {
            var errors = validator.validate(validJson);

            if (errors.isEmpty()) {
                System.out.println("Positive Test Passed: JSON is valid!");
            } else {
                System.out.println("Positive Test Failed:");
                errors.forEach(error -> System.out.println(error.getMessage()));
            }

        } catch (java.io.IOException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
        // Create invalid JSON by removing a mandatory field
        String invalidJson = validJson.replace(
                "\"requirementSummary\": \"Users can register with valid details.\",",
                ""
        );

// the negative test
        try {
            var errors = validator.validate(invalidJson);

            if (!errors.isEmpty()) {
                System.out.println("Negative Test Passed: Invalid JSON detected!");

                // Print the validation errors
                errors.forEach(error -> System.out.println(error.getMessage()));

            } else {
                System.out.println("Negative Test Failed: Invalid JSON was accepted!");
            }

        } catch (java.io.IOException e) {
            System.out.println("Validation error: " + e.getMessage());
        }

    }
}
