
package com.aiqa.agent;

public class RequirementValidator {

    // Validate one Requirement object
    public void validateRequirement(Requirement requirement) {

        // Check 1: Requirement content should not be empty
        if (requirement.getContent() == null ||
                requirement.getContent().isBlank()) {

            System.out.println("Validation Failed: Requirement content is empty");
            return;
        }

        // Get the complete requirement text
        String content = requirement.getContent();

        // Check 2: Requirement ID should exist
        if (!content.contains("Requirement ID:")) {
            System.out.println("Validation Failed: Requirement ID is missing");
            return;
        }

        // Check 3: Description should exist
        if (!content.contains("Description:")) {
            System.out.println("Validation Failed: Description is missing");
            return;
        }

        // Check 4: Acceptance Criteria should exist
        if (!content.contains("Acceptance Criteria:")) {
            System.out.println("Validation Failed: Acceptance Criteria are missing");
            return;
        }

        // All validation checks passed
        System.out.println("Validation Passed: " + requirement.getFileName());
    }
}