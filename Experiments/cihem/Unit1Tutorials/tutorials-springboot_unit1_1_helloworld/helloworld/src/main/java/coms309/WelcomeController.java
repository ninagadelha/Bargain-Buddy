package coms309;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.view.RedirectView;

@RestController
class WelcomeController {

    private final Application application;

    public WelcomeController(Application application) {
        this.application = application;
    }

    @GetMapping("/")
    public String welcome() {
        return "Hello and welcome to COMS 309 Caleb Hemmestad";
    }

    @GetMapping("/{name}")
    public String welcome(@PathVariable String name) {
        return "Hello and welcome to COMS 309: " + name;
    }

    @GetMapping("/woah")
    public RedirectView woah() {
        return new RedirectView("http://localhost:63343/helloworld/src/woah.html");
    }

    @GetMapping("/error")
    public String error() {
        return "It did not work :'(";
    }
}
