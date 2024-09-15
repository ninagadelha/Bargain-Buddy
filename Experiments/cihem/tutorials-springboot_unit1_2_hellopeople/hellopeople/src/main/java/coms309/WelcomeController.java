package coms309;

import coms309.people.Person;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Simple Hello World Controller to display the string returned
 *
 * @author Vivek Bengre
 */

@RestController
class WelcomeController {

    @GetMapping("/")
    public String welcome() {
        return "Hello and welcome to COMS 309";
    }

    @GetMapping("/me")
    public String me() {
        String style = "<html><body style='background-color: red; display: flex; justify-content: center; align-items: center; height: 100vh;'>";
        String message = "<h1>GET OFF MY COMPUTER!!</h1>";
        String end = "</body></html>";
        return style + message + end;
    }
}