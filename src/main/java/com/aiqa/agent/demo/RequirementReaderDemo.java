
//RequirementReaderDemo-->Calls the reader method-->RequirementFileReader-->Reads the file using Files.readString()
//-->Requirement text-->Returned as a Java String
package com.aiqa.agent.demo;

import com.aiqa.agent.*;
import com.aiqa.agent.service.RequirementAnalysisService;

import java.io.IOException;
import java.util.List;

import com.aiqa.agent.model.RequirementAnalysis;
import com.fasterxml.jackson.databind.ObjectMapper;

public class RequirementReaderDemo {
    public static void main(String[] args) {
        RequirementFileReader reader = new RequirementFileReader();
        OpenAIClient openAIClient = new OpenAIClient();
            // Pass the client to the analysis service
        RequirementAnalysisService analysisService =
                new RequirementAnalysisService(openAIClient);
        try {
            // Receive Requirement objects
            List<Requirement> requirements =
                    reader.readAllRequirementFiles();
            // Create the validator object
            RequirementValidator validator = new RequirementValidator();
            for (Requirement requirement : requirements) {
                // Analyze the requirement using AI
                if (requirement.getFileName().equals("test.txt")) {
                    // Display which file is being validated
                    System.out.println("\nValidating: " + requirement.getFileName());
                    // Validate the selected requirement
                    boolean isValid = validator.validateRequirement(requirement);
                    // Second condition: Continue only if validation passes
                    if (isValid) {
                       /* String aiResponse = analysisService.analyzeRequirement(requirement);
                        // Display the AI response
                        System.out.println("\nAI Requirement Analysis:");
                        System.out.println(aiResponse);*/

                        // Previous code — displayed AI response without schema validation
/*
String aiResponse = analysisService.analyzeRequirement(requirement);

System.out.println("\nAI Requirement Analysis:");
System.out.println(aiResponse);
*/

                        // Get the AI-generated JSON response
                        String aiResponse = analysisService.analyzeRequirement(requirement);

                        // Create the schema validator
                        RequirementAnalysisSchemaValidator responseValidator =
                                new RequirementAnalysisSchemaValidator();

                        // Validate the AI response against our JSON Schema
                        var validationErrors = responseValidator.validate(aiResponse);

                        // Display the result based on validation
                        if (validationErrors.isEmpty()) {
                            System.out.println("\nAI Response Schema Validation Passed!");

                            // Convert validated JSON into a Java object
                            ObjectMapper objectMapper = new ObjectMapper();
                            RequirementAnalysis analysis =
                                    objectMapper.readValue(aiResponse, RequirementAnalysis.class);
                            System.out.println("\nAI Requirement Analysis:");
                            System.out.println(aiResponse);

                            // Display selected analysis details
                            System.out.println("\nRequirement Summary:");
                            System.out.println(analysis.getRequirementSummary());

                            System.out.println("\nOverall Status:");
                            System.out.println(analysis.getOverallStatus());

                            System.out.println("\nTotal Acceptance Criteria:");
                            System.out.println(analysis.getAcceptanceCriteria().size());

                            System.out.println("\nTotal Derived Scenarios:");
                            System.out.println(analysis.getDerivedScenarios().size());
                        } else {
                            System.out.println("\nAI Response Schema Validation Failed!");
                            System.out.println(validationErrors);
                        }
                    }
                }else{
                    System.out.println("Skipping file because it is not selected for AI analysis: "
                            + requirement.getFileName());
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading requirements: " + e.getMessage());
        }
    }
}
