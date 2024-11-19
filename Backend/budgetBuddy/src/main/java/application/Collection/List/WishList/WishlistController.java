package application.Collection.List.WishList;

import application.Collection.Items.Item;
import application.Collection.Items.ItemRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//deleting item from items is akin to deleting the item from the wishlist ex: wishlist <- item
//Code may not be completely decoupled post-transfer
@RestController
public class WishlistController {

    @Autowired
    WishlistRepository wishlistRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @Autowired
    private ItemRepository itemsRepository;

    @Operation(summary = "Get all wishlists for a user",
            description = "Fetches all wishlists associated with a given user ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved lists",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Wishlist.class))),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Lists not found for the user",
                    content = @Content)
    })
    @GetMapping(path = "/wishlist")
    Wishlist getWishlist(@RequestParam int userId) {
        return wishlistRepository.findByUserId(userId).get(0);
    }

    @Operation(summary = "Get all wishlists",
            description = "Fetches all wishlists")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved lists",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Wishlist.class))),
    })
    @GetMapping(path = "/wishlists")
    List<Wishlist> getAllWishlists() {
        return wishlistRepository.findAll();
    }

    @Operation(summary = "Gets specific wishlist from database",
            description = "Fetches one wishlist associated with a given ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved wishlist",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Wishlist.class))),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "wishlist not found for the ID",
                    content = @Content)
    })
    @GetMapping(path = "/wishlist/{id}")
    Wishlist getWishlistById(@PathVariable int id) {
        return wishlistRepository.findById(id);
    }

    @Operation(summary = "Add item to list",
            description = "Adds item to a list")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully added item",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "List not found for the user",
                    content = @Content)
    })
    @PostMapping(path = "/wishlist/add")
    String addItem(@RequestBody Item item){
        if(item == null)
            return failure;
        itemsRepository.save(item);
        Wishlist wishlist = wishlistRepository.findByUserId(item.getUserId()).get(0);
        if(wishlist == null)
            return failure;
        int total = wishlist.getTotal() + item.getPrice();
        wishlist.setTotal(total);
        wishlistRepository.save(wishlist);
        return success;
    }

    @Operation(summary = "Add list to user",
            description = "Adds list to a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully added list",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content)
    })
    @PostMapping(path = "/wishlist")
    String createWishlist(@RequestBody Wishlist wishlist) {
        if (wishlist == null)
            return failure;
        wishlistRepository.save(wishlist);
        return success;
    }

    @Operation(summary = "Updates a list",
            description = "Changes elements in a list")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully changed list",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "List not found for the ID",
                    content = @Content)
    })
    @PutMapping(path = "/wishlist/{id}")
    Wishlist updateWishlist(@PathVariable int id, @RequestBody Wishlist request) {
        Wishlist wishlist = wishlistRepository.findById(id);
        if (wishlist == null)
            return null;
        request.setId(id);
        wishlistRepository.save(request);
        return wishlistRepository.findById(id);
    }

    @Operation(summary = "Deletes an item from the list",
            description = "Deletes the item associated with it")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully deleted item from list",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Item not found for the ID",
                    content = @Content)
    })
    @DeleteMapping(path = "/wishlists/delete/{id}")
    String deleteItem(@PathVariable int id){
        Item item = itemsRepository.findById(id);
        if(item == null)
            return failure;
        Wishlist wishlist = wishlistRepository.findByUserId(item.getUserId()).get(0);
        if(wishlist == null)
            return failure;
        int total = wishlist.getTotal() - item.getPrice();
        wishlist.setTotal(total);
        wishlistRepository.save(wishlist);
        itemsRepository.deleteById(id);
        return success;
    }

    @Operation(summary = "Deletes a list",
            description = "Deletes a list and all the items associated with it")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully deleted list",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "List not found for the ID",
                    content = @Content)
    })
    @DeleteMapping(path = "/wishlist/{id}")
    String deleteWishlist(@PathVariable int id) {
        Wishlist wishlist = wishlistRepository.findById(id);
        List<Item> items = itemsRepository.findByUserId(wishlist.getUserId());
        for(Item item : items) {
            itemsRepository.deleteById(item.getId());
        }
        wishlistRepository.deleteById(id);
        return success;
    }

}
