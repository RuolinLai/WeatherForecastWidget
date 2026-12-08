package com.summative;

import java.time.Duration;
import java.util.prefs.Preferences;

import dev.langchain4j.model.openai.OpenAiChatModel;

public class AiService {
    //---the api key is saved on this computer, so the user only needs to enter it once---
    private static final Preferences PREFS = Preferences.userNodeForPackage(AiService.class);
    private static final String KEY_NAME = "groq_api_key";

    private static final String BASE_URL = "https://api.groq.com/openai/v1";

    public static String getApiKey() {
        return PREFS.get(KEY_NAME, "");
    }

    public static void setApiKey(String key) {
        PREFS.put(KEY_NAME, key.trim());
    }

    public static boolean hasApiKey() {
        return !getApiKey().isEmpty();
    }

    public static String getAiReading(String question , weatherData wData) {
        if (!hasApiKey()) {
            return "error: no Groq API key yet. Right click the pet and choose \"Set Groq API key\" first.";
        }

        OpenAiChatModel model = OpenAiChatModel.builder()
                .apiKey(getApiKey())
                .baseUrl(BASE_URL)
                .modelName("openai/gpt-oss-20b")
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
            String msg = String.valueOf(e.getMessage());
            if (msg.contains("401") || msg.toLowerCase().contains("invalid api key")) {
                return "error: your Groq API key is invalid. Right click the pet and choose \"Set Groq API key\" to fix it.";
            }
            return "error: " + msg;
        }
    }
}
