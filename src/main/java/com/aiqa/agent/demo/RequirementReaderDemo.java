
//RequirementReaderDemo-->Calls the reader method-->RequirementFileReader-->Reads the file using Files.readString()
//-->Requirement text-->Returned as a Java String
package com.aiqa.agent.demo;

import com.aiqa.agent.Requirement;
import com.aiqa.agent.RequirementFileReader;
import com.aiqa.agent.RequirementValidator;

import java.io.IOException;
import java.util.List;

public class RequirementReaderDemo {
    public static void main(String[] args) {
        RequirementFileReader reader = new RequirementFileReader();
        try {
            // Receive Requirement objects
            List<Requirement> requirements =
                    reader.readAllRequirementFiles();
            // Create the validator object
            RequirementValidator validator = new RequirementValidator();
            // Validate every requirement
            for (Requirement requirement : requirements) {
                // Display which file is being validated
                System.out.println("\nValidating: " + requirement.getFileName());
                // Pass the Requirement object to the validator
                validator.validateRequirement(requirement);
            }
        } catch (IOException e) {

            // Handle folder-level reading errors
            System.out.println("Error reading requirements: " + e.getMessage());
        }
    }
}
