package com.aiqa.agent.client;

import com.aiqa.agent.schema.RequirementSchemaLoader;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.aiqa.agent.config.AIModelConfig;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import com.openai.models.responses.ResponseFormatTextJsonSchemaConfig;
import com.openai.models.responses.ResponseTextConfig;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.openai.core.JsonValue;
import com.openai.models.responses.ResponseFormatTextJsonSchemaConfig.Schema;

import java.io.IOException;
import java.util.stream.Collectors;

public class OpenAIClient {

    public com.openai.client.OpenAIClient createClient() {
        // Read OPENAI_API_KEY from the environment and initialize the client
        return OpenAIOkHttpClient.fromEnv();
    }
    // Send a prompt to the configured AI model and return its response
    public String generateResponse(String prompt) throws IOException {
        RequirementSchemaLoader schemaLoader = new RequirementSchemaLoader();
        String schema = schemaLoader.loadSchema();
        // Convert the schema JSON string into a Jackson JSON tree
        JsonNode schemaNode = new ObjectMapper().readTree(schema);
// Create the OpenAI SDK schema object
        Schema.Builder schemaBuilder = Schema.builder();
// Copy every schema property into the SDK schema
        schemaNode.fields().forEachRemaining(entry ->
                schemaBuilder.putAdditionalProperty(
                        entry.getKey(),
                        JsonValue.fromJsonNode(entry.getValue()))
        );

        // Build the final schema object
        Schema schemaObject = schemaBuilder.build();
        // Configure OpenAI to return JSON matching our schema
        ResponseTextConfig textConfig = ResponseTextConfig.builder()
                .format(ResponseFormatTextJsonSchemaConfig.builder()
                        .name("requirement_analysis")
                        .schema(schemaObject)
                        .strict(true)
                        .build())
                .build();

        // Create the API client
        com.openai.client.OpenAIClient client = createClient();
        // Prepare the request with the prompt and model name
        ResponseCreateParams params = ResponseCreateParams.builder()
                .input(prompt)
                .text(textConfig)
                .model(AIModelConfig.MODEL_NAME).build();

        // Send the request to OpenAI
        Response response = client.responses().create(params);
        // Extract the generated text from the response
        return response.outputOrThrow().stream()
                .flatMap(item -> item.message().stream())
                .flatMap(message -> message.contentOrThrow().stream())
                .flatMap(content -> content.outputText().stream())
                .flatMap(outputText -> outputText.text().stream())
                .collect(Collectors.joining("\n"));
    }
}

