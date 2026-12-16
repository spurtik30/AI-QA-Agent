
package com.aiqa.agent.validator;

import com.aiqa.agent.model.Requirement;

public class RequirementValidator {

    // Validate one Requirement object
    public boolean validateRequirement(Requirement requirement) {
        if (requirement.getContent() == null ||
                requirement.getContent().isBlank()) {
            System.out.println("Validation Failed: Requirement content is empty");
            return false;
        }
        String content = requirement.getContent();
        if (!content.contains("Requirement ID:")) {
            System.out.println("Validation Failed: Requirement ID is missing");
            return false;
        }
        if (!content.contains("Description:")) {
            System.out.println("Validation Failed: Description is missing");
            return false;
        }
        if (!content.contains("Acceptance Criteria:")) {
            System.out.println("Validation Failed: Acceptance Criteria are missing");
            return false;
        }
        System.out.println("Validation Passed: " + requirement.getFileName());
        return true;
    }
    }
