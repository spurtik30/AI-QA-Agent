
//RequirementReaderDemo-->Calls the reader method-->RequirementFileReader-->Reads the file using Files.readString()
//-->Requirement text-->Returned as a Java String
package com.aiqa.agent.demo;

import com.aiqa.agent.client.OpenAIClient;
import com.aiqa.agent.model.Requirement;
import com.aiqa.agent.reader.RequirementFileReader;
import com.aiqa.agent.service.RequirementAnalysisService;

import java.io.IOException;
import java.util.List;

import com.aiqa.agent.model.RequirementAnalysis;
import com.aiqa.agent.validator.RequirementAnalysisSchemaValidator;
import com.aiqa.agent.validator.RequirementValidator;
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
            ObjectMapper objectMapper = new ObjectMapper();
            for (Requirement requirement : requirements) {
                // Analyze the requirement using AI
                if (requirement.getFileName().equals("test.txt")) {
                    // Display which file is being validated
                    System.out.println("\nValidating: " + requirement.getFileName());
                    // Validate the selected requirement
                    boolean isValid = validator.validateRequirement(requirement);
                    if (isValid) {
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
                            RequirementAnalysis analysis =
                                    objectMapper.readValue(aiResponse, RequirementAnalysis.class);

                            // Delegate all display operations to another class
                            RequirementAnalysisDisplay.displayAnalysis(analysis);

                        } else {
                            System.out.println("\nAI Response Schema Validation Failed!");
                            System.out.println(validationErrors);
                        }

                    } else {
                        System.out.println("Requirement validation failed. Skipping AI analysis.");
                    }

                } else {
                    System.out.println("Skipping file because it is not selected for AI analysis: "
                            + requirement.getFileName());
                }

            }

        } catch (IOException e) {
            System.out.println("Error reading requirements: " + e.getMessage());
        }
    }
}
