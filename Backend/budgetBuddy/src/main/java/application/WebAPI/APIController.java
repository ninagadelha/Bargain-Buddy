package application.WebAPI;

//Author: Nate Couture

//WebAPI controller for Ebay developer API

import application.Posts.PostDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@RestController
public class APIController {

    @Autowired
    private EbayAuth auth;


    @Operation(summary = "Gets items in the product catalog")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved items in catalog",
                    content = @Content),
            @ApiResponse(responseCode = "500",
                    description = "Token authentication error",
                    content = @Content)
    })
    @GetMapping(path = "/searchProducts")
    public String searchItems(@RequestParam String query) throws Exception {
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
