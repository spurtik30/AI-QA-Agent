package com.aiqa.agent.schema;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class RequirementSchemaLoader {

    public String loadSchema() throws IOException {
        // Locate the schema file inside the resources folder
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("schemas/requirement-analysis.schema.json");
        // Check whether the schema file exists
        if (inputStream == null) {
            throw new IOException("Requirement analysis schema not found");
        }
        // Read the file content and convert it into a String
        try(inputStream){
            return  new String(inputStream.readAllBytes(),StandardCharsets.UTF_8);
        }
    }
}
