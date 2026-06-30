package com.summative;

import java.time.Duration;

import dev.langchain4j.model.openai.OpenAiChatModel;

public class AiService {
    private static final String API_KEY = "";
    
    private static final String BASE_URL = "https://api.groq.com/openai/v1"; 

    public static String getAiReading(String question , weatherData wData) {
        OpenAiChatModel model = OpenAiChatModel.builder()
                .apiKey(API_KEY)
                .baseUrl(BASE_URL)
                .modelName("llama-3.1-8b-instant")
                .timeout(Duration.ofSeconds(30))
                .build();

        String prompt = "You are responsible for everything related to weather forecast. Here is the question from the user:'" + question + 
                        "'. The raw data about weather are: '" + wData.toString() +
                        "[RULES]\n" + //
                        "1. Do NOT include raw technical terms, internal IDs, or raw codes (e.g., NEVER say 'weather code 0', 'status code', or print json keys). \n" + 
                        "2. Translate raw data into human-friendly language (e.g., convert 'weather code 0' to 'sunny/clear sky').\n" +
                        "3. Blend key data into your answer naturally. For example, instead of listing data, say: 'It's a beautiful sunny day! The temperature is 25°C, but it feels like 23°C.'" +
                        "4. Answer the user's question directly based on these insights";

        try {
            return model.generate(prompt);
        } catch (Exception e) {
            e.printStackTrace();
            return "error: plz check your internet connection.";
        }
    }
}