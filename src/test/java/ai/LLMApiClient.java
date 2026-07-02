package ai;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class LLMApiClient {
    private static final String API_KEY = System.getenv("GEMINI_API_KEY");
    private static final String API_URL =
    "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + API_KEY;

    public static String explainFailure(String testName, String errorDetails) throws Exception {
        if (API_KEY == null || API_KEY.isBlank()) {
            return "[ERROR: GEMINI_API_KEY environment variable is not set]";
        }

        String prompt = "A Selenium/API test named '" + testName + "' failed with this detail:\n\n"
                + errorDetails
                + "\n\nIn plain English: (1) explain what likely broke, "
                + "(2) suggest one concrete fix. Keep it under 100 words.";

        ObjectMapper mapper = new ObjectMapper();
        String bodyJson = String.format("""
            {
              "contents": [{
                "parts": [{ "text": %s }]
              }]
            }
            """, mapper.writeValueAsString(prompt));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(bodyJson))
                .build();

        HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Gemini raw response: " + response.body());

        JsonNode root = mapper.readTree(response.body());
        JsonNode textNode = root.at("/candidates/0/content/parts/0/text");
        if (textNode.isMissingNode()) {
            return "[ERROR: Unexpected Gemini response: " + response.body() + "]";
        }
        return textNode.asText();
    }
}