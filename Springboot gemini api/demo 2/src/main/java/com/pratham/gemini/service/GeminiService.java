package com.pratham.gemini.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final Client client;

    public GeminiService() {
        // 🔑 Set your Gemini API key programmatically before creating the client
        System.setProperty("GOOGLE_GENAI_API_KEY", "YOUR_API_KEY_HERE");

        this.client = new Client(); // Now the SDK picks up the key from system property
    }

    public String generateText(String prompt) {
        // You can use gemini-1.5-flash (fast) or gemini-1.5-pro (accurate)
        GenerateContentResponse response = client.models()
                .generateContent("gemini-1.5-flash", prompt, null);

        return response.text();
    }
}
