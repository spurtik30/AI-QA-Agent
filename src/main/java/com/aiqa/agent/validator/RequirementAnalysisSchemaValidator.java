package com.aiqa.agent.validator;

import com.aiqa.agent.schema.RequirementSchemaLoader;
import com.networknt.schema.Error;
import com.networknt.schema.InputFormat;
import com.networknt.schema.Schema;
import com.networknt.schema.SchemaRegistry;
import com.networknt.schema.SpecificationVersion;

import java.io.IOException;
import java.util.List;

public class RequirementAnalysisSchemaValidator {

    public List<Error> validate(String jsonContent) throws IOException {

        // Load our existing JSON Schema file
        RequirementSchemaLoader requirementSchemaLoader = new RequirementSchemaLoader();
        String schemaContent = requirementSchemaLoader.loadSchema();
// Configure the validator to use JSON Schema Draft 2020-12
        SchemaRegistry registry = SchemaRegistry.withDefaultDialect( SpecificationVersion.DRAFT_2020_12);
        Schema schema = registry.getSchema(schemaContent);
        return schema.validate(jsonContent, InputFormat.JSON);
    }

}
