package com.aiqa.agent.demo;

import com.aiqa.agent.client.OpenAIClient;

import java.io.IOException;

public class OpenAIClientDemo {

    public static void main(String[] args) throws IOException {

    OpenAIClient openAIClient = new OpenAIClient();
    String response = openAIClient.generateResponse(
            "Explain what a software QA tester does in two sentences.");
    System.out.println("AI Response:");
        System.out.println(response);

}}
