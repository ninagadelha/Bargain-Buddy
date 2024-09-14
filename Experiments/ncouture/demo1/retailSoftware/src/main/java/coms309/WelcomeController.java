package coms309;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Simple Hello World Controller to tell operator what the software can do
 *
 * @author Nate Couture
 */

@RestController
class WelcomeController {

    @GetMapping("/")
    public String welcome() {
        return "Hello to your operation software. Here are some of the things I can do: \n" +
                "Add and keep track of products in your inventory. \n" +
                "Search and sort goods based on price, brand name, or name";
    }
}
