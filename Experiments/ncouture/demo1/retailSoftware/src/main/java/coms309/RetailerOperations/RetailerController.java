package coms309.RetailerOperations;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/**
 * Controller used to showcase Create and Read from a LIST
 *
 * @author Nate Couture
 */

@RestController
public class RetailerController {

    // Note that there is only ONE instance of ProductController in
    // Springboot system.

    HashMap<Product, Integer> productDatabase = new HashMap<>();

    //CRUDL (create/read/update/delete/list)
    // use POST, GET, PUT, DELETE, GET methods for CRUDL

    // THIS IS THE LIST OPERATION
    // gets all the products in the list and returns it in JSON format
    // This controller takes no input.
    // Springboot automatically converts the list to JSON format
    // in this case because of @ResponseBody
    // Note: To LIST, we use the GET method
    @GetMapping("/products")
    public HashMap<Product, Integer> getAllProducts() {
        return productDatabase;
    }

    @GetMapping("/numberOfProducts")
    public int getNumberOfProducts() {
        Iterator<Product> collection = productDatabase.keySet().iterator();
        int rawNumber = 0;
        while (collection.hasNext()) {
            Product temp = collection.next();
            rawNumber += productDatabase.get(temp);
        }
        return rawNumber;
    }

    // THIS IS THE CREATE OPERATION
    // springboot automatically converts JSON input into a person object and
    // the method below enters it into the list.
    // It returns a string message in THIS example.
    // in this case because of @ResponseBody
    // Note: To CREATE we use POST method
    //If we are adding a product, first check if it is new with brand and product name.
    @PostMapping("/product")
    public String addProduct(@RequestBody Product product) {
        System.out.println(product);
        int quantity = productDatabase.getOrDefault(product, 0);
        productDatabase.put(product, quantity + 1);

        if (quantity == 0) {
            return "New product added: " + product.getBrand() + " " + product.getProduct();
        } else {
            return "Product quantity increased: " + product.getBrand() + " " + product.getProduct();
        }
    }

    // THIS IS THE READ OPERATION
    // Springboot gets the PATHVARIABLE from the URL
    // We extract the person from the HashMap.
    // springboot automatically converts Person to JSON format when we return it
    // in this case because of @ResponseBody
    // Note: To READ we use GET method
    //This function gets searches products in database and returns matching ones matching description
    @GetMapping("/products/{productDescription}")
    public List<Product> getProductsInStock(@PathVariable String productDescription) {
        Iterator<Product> collection = productDatabase.keySet().iterator();
        List<Product> list = new ArrayList<>();
        while (collection.hasNext()) {
            Product temp = collection.next();
            //If name matches then add product to returned list
            if ((temp.getProduct().compareTo(productDescription) == 0 || temp.getBrand().compareTo(productDescription) == 0)) {
                list.add(temp);
            }
        }
        return list;
    }

    // THIS IS THE UPDATE OPERATION
    // We extract the person from the HashMap and modify it.
    // Springboot automatically converts the Person to JSON format
    // Springboot gets the PATHVARIABLE from the URL
    // Here we are returning what we sent to the method
    // in this case because of @ResponseBody
    // Note: To UPDATE we use PUT method
    //Is updating the Hashmap after a purchase, not deleting
    //Could update the return value of this method
    @PutMapping("/products")
    public int buyProduct(@RequestBody Product product) {
        if (productDatabase.containsKey(product) && productDatabase.get(product) != 0) {
            productDatabase.replace(product, productDatabase.get(product) - 1);
        }
        return productDatabase.get(product);
    }

    // THIS IS THE DELETE OPERATION
    // Springboot gets the PATHVARIABLE from the URL
    // We return the entire list -- converted to JSON
    // in this case because of @ResponseBody
    // Note: To DELETE we use delete method
    //Removes a product from the database
    @DeleteMapping("/products")
    public HashMap<Product, Integer> removeProductFromDatabase(@RequestBody Product product) {
        productDatabase.remove(product);
        return productDatabase;
    }
}

