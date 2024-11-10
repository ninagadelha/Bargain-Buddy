package application.WebAPI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class EbayAuth{

    private String clientId;
    private String clientSecret;

    // Constructor to initialize the client ID and client secret
    public EbayAuth(){
        this.clientId = System.getenv("EBAY_CLIENT_ID");;
        this.clientSecret = System.getenv("EBAY_CLIENT_SECRET");
    }

    // Method to get OAuth access token
    public String getAccessToken() throws IOException {
        // eBay OAuth endpoint for sandbox (use production URL in production)
        String url = "https://api.sandbox.ebay.com/identity/v1/oauth2/token";

        // Encode clientId:clientSecret into Base64 for Authorization header
        String auth = clientId + ":" + clientSecret;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));

        // Create URL connection
        HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Authorization", "Basic " + encodedAuth);
        connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        connection.setDoOutput(true);

        // Prepare POST data for OAuth token request
        String postData = "grant_type=client_credentials&scope=https://api.ebay.com/oauth/api_scope";

        // Send POST request
        try (OutputStream os = connection.getOutputStream()) {
            byte[] input = postData.getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }

        // Read response
        StringBuilder response = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            String responseLine;
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine);
            }
        }

        // Parse and return access token from response (JSON format)
        String responseBody = response.toString();
        String accessToken = parseAccessToken(responseBody);
        return accessToken;
    }

    // Parse the access token from JSON response
    private String parseAccessToken(String responseBody) {
        String token = null;
        int startIdx = responseBody.indexOf("\"access_token\":\"") + "\"access_token\":\"".length();
        int endIdx = responseBody.indexOf("\"", startIdx);
        if (startIdx > 0 && endIdx > 0) {
            token = responseBody.substring(startIdx, endIdx);
        }
        return token;
    }

}

