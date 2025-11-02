package Practice;

import java.io.*;
import java.net.*;

public class GeminiApiTest {

    public static void main(String[] args) {
        try{

            String apiKey = "AIzaSyBebe1htE5-nyVhb1dzm1WnI8RGL58fO04";
            String model = "gemini-2.0-flash";

            String endpoint = "https://generativelanguage.googleapis.com/v1beta/models/"
                    + model + ":generateContent?key=" + apiKey;

            String jsonBody = """
                {
                  "contents": [
                    {
                      "parts": [
                        { "text": "Explain Java in one sentence." }
                      ]
                    }
                  ]
                }
                """;

            URL url = new URL(endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonBody.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), "utf-8"))) {
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    response.append(line.trim());
                }
                System.out.println("Gemini Response: " + response.toString());


//                String responseStr = response.toString();
//
//                int start = responseStr.indexOf("\"text\":");
//                if (start != -1) {
//                    start = responseStr.indexOf("\"", start + 7) + 1;
//                    int end = responseStr.indexOf("\"", start);
//                    String answer = responseStr.substring(start, end);
//                    System.out.println("Gemini Answer: " + answer);
//                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
