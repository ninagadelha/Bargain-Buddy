package coms309.people;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

/**
 * Controller used to showcase Create and Read from a LIST
 *
 * @author Vivek Bengre
 */

@RestController
public class ProductController {

    // Note that there is only ONE instance of PeopleController in 
    // Springboot system.
    HashMap<Object, Product> productList = new  HashMap<>();

    private double total;

    //CRUDL (create/read/update/delete/list)
    // use POST, GET, PUT, DELETE, GET methods for CRUDL

    // THIS IS THE LIST OPERATION
    // gets all the people in the list and returns it in JSON format
    // This controller takes no input. 
    // Springboot automatically converts the list to JSON format 
    // in this case because of @ResponseBody
    // Note: To LIST, we use the GET method
    @GetMapping("/product")
    public  HashMap<Object,Product> getAllProduct() {
        return productList;
    }

    // THIS IS THE CREATE OPERATION
    // springboot automatically converts JSON input into a person object and 
    // the method below enters it into the list.
    // It returns a string message in THIS example.
    // in this case because of @ResponseBody
    // Note: To CREATE we use POST method
    @PostMapping("/product")
    public String createProduct(@RequestBody Product product) {
        System.out.println(product);
        productList.put(product.getProduct(), product);
        total += product.getPrice();
        return "New product "+ product.getProduct() + " Saved.\nCart total = $" + total;
    }

    // THIS IS THE READ OPERATION
    // Springboot gets the PATHVARIABLE from the URL
    // We extract the person from the HashMap.
    // springboot automatically converts Person to JSON format when we return it
    // in this case because of @ResponseBody
    // Note: To READ we use GET method
    @GetMapping("/product/{product}")
    public Product getProduct(@PathVariable Product product) {
        Product p = productList.get(product);
        return p;
    }

    // THIS IS THE UPDATE OPERATION
    // We extract the person from the HashMap and modify it.
    // Springboot automatically converts the Person to JSON format
    // Springboot gets the PATHVARIABLE from the URL
    // Here we are returning what we sent to the method
    // in this case because of @ResponseBody
    // Note: To UPDATE we use PUT method
    @PutMapping("/product/{product}")
    public Product updateProduct(@PathVariable Product product, @RequestBody Product p) {
        total -= product.getPrice();
        total += p.getPrice();
        productList.replace(product, p);
        return productList.get(product);
    }

    // THIS IS THE DELETE OPERATION
    // Springboot gets the PATHVARIABLE from the URL
    // We return the entire list -- converted to JSON
    // in this case because of @ResponseBody
    // Note: To DELETE we use delete method
    
    @DeleteMapping("/product/{product}")
    public HashMap<Object, Product> deleteProduct(@PathVariable Product product) {
        total -= product.getPrice();
        productList.remove(product);
        return productList;
    }
}

