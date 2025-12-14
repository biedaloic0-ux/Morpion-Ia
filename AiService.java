package ai;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class AiService implements IAServiceInterface {

    private static final String API_KEY = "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";

    private static final String API_URL =
            "https://api.groq.com/openai/v1/chat/completions";

    public String askAi(String prompt) throws IOException, InterruptedException {

        // Construction du JSON envoyé à l'API
        String json = "{"
                + "\"model\": \"openai/gpt-oss-20b\","
                + "\"messages\": ["
                + "  {\"role\": \"user\", \"content\": \"" + escapeJson(prompt) + "\"}"
                + "]"
                + "}";

        // Préparation de la requête HTTP
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + API_KEY)
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        // Client HTTP
        HttpClient client = HttpClient.newHttpClient();

        // Envoi et réponse
        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    
    private String escapeJson(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }
}
