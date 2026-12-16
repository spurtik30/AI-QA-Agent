package com.aiqa.agent.service;

import com.aiqa.agent.client.OpenAIClient;
import com.aiqa.agent.model.Requirement;

import java.io.IOException;

public class RequirementAnalysisService {

    private final OpenAIClient openAIClient;

    // Receive the OpenAI client through the constructor
    public RequirementAnalysisService(OpenAIClient openAIClient) {
        this.openAIClient = openAIClient;
    }

    // Analyze the requirement using OpenAI
    public String analyzeRequirement(Requirement requirement) throws IOException {
        // Extract the actual requirement text
        String requirementText = requirement.getContent();
        // Define what the AI should do with the requirement
        String prompt = """
            You are an experienced Software QA Engineer.

            Analyze the complete requirement provided below.

            Your tasks:
            1. Summarize the requirement.
            2. Extract all original acceptance criteria.
            3. Identify unclear or incomplete acceptance criteria.
            4. Identify missing information.
            5. Derive positive, negative, boundary and edge test scenarios.
            6. Link every derived scenario to its original acceptance criterion.
            7. Assess each acceptance criterion using only:
               ADEQUATELY_COVERED,
               MORE_SCENARIOS_REQUIRED,
               NEEDS_CLARIFICATION.
            8. Provide recommendations for unclear requirements.

            Important:
            - Do not invent business rules.
            - Do not assume behavior that is not specified.
            - Preserve all original acceptance criteria.
            - Explain why clarification is needed.

            Requirement to analyze:

            %s
            """.formatted(requirementText);
        // Send the instructions and requirement to OpenAI
        return openAIClient.generateResponse(prompt);
    }
}