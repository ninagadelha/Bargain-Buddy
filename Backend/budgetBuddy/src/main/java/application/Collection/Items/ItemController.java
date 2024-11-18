package application.Collection.Items;

import application.Collection.List.WishList.Wishlist;
import application.Collection.List.WishList.WishlistRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jmx.export.annotation.ManagedOperation;
import org.springframework.web.bind.annotation.*;


import java.util.List;

/**
 *
 * @author Caleb and Nate
 *
 */

//Could actually make this a parent class to other list controllers **
//Dependency/knowledge hierarchy should go one way
@RestController
public class ItemController {

    @Autowired
    ItemRepository itemsRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/items")
    List<Item> getAllItemsForUser(@RequestParam int userId){
        return itemsRepository.findByUserId(userId);
    }

    @GetMapping(path = "/items/category")
    List<Item> getItemsByCategory(@RequestParam String category){
        return itemsRepository.findByCategory(category);
    }

    @GetMapping(path = "/allItems")
    List<Item> getAllItems(){
        return itemsRepository.findAll();
    }

    @GetMapping(path = "/items/{id}")
    Item getItemById(@PathVariable int id){
        return itemsRepository.findById(id);
    }


}
