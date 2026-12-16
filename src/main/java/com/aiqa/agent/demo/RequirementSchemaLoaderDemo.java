package com.aiqa.agent.demo;

import com.aiqa.agent.schema.RequirementSchemaLoader;

import java.io.IOException;

public class RequirementSchemaLoaderDemo {
    public static void main(String[] args) throws IOException {

        RequirementSchemaLoader requirementSchemaLoader = new RequirementSchemaLoader();
        String schema =requirementSchemaLoader.loadSchema();
        System.out.println("Schema loaded successfully! ::" + schema);
    }
}
