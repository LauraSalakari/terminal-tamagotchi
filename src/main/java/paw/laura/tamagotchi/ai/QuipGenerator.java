package paw.laura.tamagotchi.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import paw.laura.tamagotchi.Mood;
import paw.laura.tamagotchi.Pet;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class QuipGenerator {
    private static final HttpClient client = HttpClient.newHttpClient();
    private final String apiKey = System.getenv("LLM_API_KEY");

    public static String generateQuip(Pet pet) {
        String prompt = buildPrompt(pet);

        try {
            return callApi(prompt);
        } catch (Exception e) {
            return fallbackQuip(pet.getMood());
        }
    }

    private static String buildPrompt(Pet pet) {
        return """
                You are %s, a Tamagotchi pet with a big personality.
                
                Your current stats:
                  - Mood: %s
                  - Hunger: %d/100 (higher values are hungrier!)
                  - Happiness: %d/100
                  - Energy: %d/100
                  - Age: %d days old
                  - Sleeping: %s
                
                One SHORT quip UNDER 30 CHARACTERS reflecting mood and stats.
                Example: I'm feeling bouncy!
                Return ONLY the quip, NO quotation marks.
                """.formatted(pet.getName(), pet.getMood(), pet.getHunger(), pet.getHappiness(), pet.getEnergy(), pet.getAge(), pet.isSleeping() ? "yes" : "no").replace("\n", "\\n");
    }

    private static String callApi(String prompt) {
        String json = """
                {
                  "model": "phi3",
                  "prompt": "%s",
                  "stream": false,
                  "options": {
                              "num_predict": 40
                            }
                }
                """.formatted(prompt);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:11434/api/generate"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        try {
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(response.body());

            return node.get("response").asText();

        } catch (IOException e) {
            throw new RuntimeException("Failed to generate quip", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // important!
            throw new RuntimeException("Failed to generate quip", e);
        }

    }

    private static String fallbackQuip(Mood mood) {
        return switch (mood) {
            case ECSTATIC -> "Hihihi you're my favourite!";
            case HAPPY -> "Today's the best!";
            case CONTENT -> "I'm feeling good.";
            case BORED -> "I'm bored, let's play!";
            case HUNGRY -> "Feed me now human!!";
            case MISERABLE -> "Nothing even matters...";
            case TIRED -> "I'm here!...Zzzzz...What?";
        };
    }
}
