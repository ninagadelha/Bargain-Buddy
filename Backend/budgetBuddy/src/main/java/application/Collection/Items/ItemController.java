package application.Collection.Items;

import application.Collection.List.WishList.Wishlist;
import application.Collection.List.WishList.WishlistRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jmx.export.annotation.ManagedOperation;
import org.springframework.web.bind.annotation.*;


import java.awt.print.Book;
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


    @Operation(summary = "Get all items for a user",
            description = "Fetches all items associated with a given user ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved items",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Item.class))),
            @ApiResponse(responseCode = "404",
                    description = "Items not found for the user",
                    content = @Content)
    })
    @GetMapping(path = "/items")
    List<Item> getAllItemsForUser(@RequestParam int userId){
        return itemsRepository.findByUserId(userId);
    }


    @Operation(summary = "Get all items by specific category",
            description = "Fetches all items associated with a given category")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved items",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Item.class))),
            @ApiResponse(responseCode = "404",
                    description = "Items not found for the category given.",
                    content = @Content)
    })
    @GetMapping(path = "/items/category")
    List<Item> getItemsByCategory(@RequestParam String category){
        return itemsRepository.findByCategory(category);
    }


    @Operation(summary = "Get all items in the database")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved items",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Item.class)))
    })
    @GetMapping(path = "/allItems")
    List<Item> getAllItems(){
        return itemsRepository.findAll();
    }

    @Operation(summary = "Get an item by item id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved item",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Item.class))),
            @ApiResponse(responseCode = "404",
                    description = "Items not found",
                    content = @Content)
    })
    @GetMapping(path = "/items/{id}")
    Item getItemById(@PathVariable int id){
        return itemsRepository.findById(id);
    }


}
