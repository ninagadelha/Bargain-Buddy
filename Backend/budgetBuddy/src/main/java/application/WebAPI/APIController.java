package application.WebAPI;

//Author: Nate Couture

//WebAPI controller for Ebay developer API

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@RestController
public class APIController {

    private EbayAuth auth;

    @GetMapping(path = "\"/users\"")
    public String searchItems(String query) throws Exception {
        String url = "https://api.sandbox.ebay.com/buy/browse/v1/item_summary/search?q=" + query;

        HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Authorization", "Bearer " + auth.getAccessToken());


        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();

        return response.toString();
    }

}
