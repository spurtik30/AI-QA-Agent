package com.aiqa.agent;

import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.aiqa.agent.config.AIModelConfig;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;

import java.util.stream.Collectors;

public class OpenAIClient {

    public com.openai.client.OpenAIClient createClient() {
        // Read OPENAI_API_KEY from the environment and initialize the client
        return OpenAIOkHttpClient.fromEnv();
    }
    // Send a prompt to the configured AI model and return its response
    public String generateResponse(String prompt) {

        // Create the API client
        com.openai.client.OpenAIClient client = createClient();

        // Prepare the request with the prompt and model name
        ResponseCreateParams params = ResponseCreateParams.builder()
                .input(prompt)
                .model(AIModelConfig.MODEL_NAME)
                .build();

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

