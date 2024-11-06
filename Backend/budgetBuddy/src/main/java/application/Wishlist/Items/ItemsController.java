package application.Wishlist.Items;

import application.Wishlist.Wishlists.Wishlist;
import application.Wishlist.Wishlists.WishlistRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 *
 * @author Caleb and Nate
 *
 */

@RestController
public class ItemsController {

    @Autowired
    ItemsRepository itemsRepository;
    @Autowired
    WishlistRepository wishlistRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/items")
    List<Items> getAllItemsForUser(@RequestParam int userId){
        return itemsRepository.findByUserId(userId);
    }

    @GetMapping(path = "/itemsPurchased")
    List<Items> getAllPurchasedItemsForUser(@RequestParam int purchasedBy){
        return itemsRepository.findPurchasedByUserId(purchasedBy);
    }

    @GetMapping(path = "/items/category")
    List<Items> getItemsByCategory(@RequestParam String category){
        return itemsRepository.findByCategory(category);
    }

    @GetMapping(path = "/allItems")
    List<Items> getAllItems(){
        return itemsRepository.findAll();
    }

    @GetMapping(path = "/items/{id}")
    Items getItemById(@PathVariable int id){
        return itemsRepository.findById(id);
    }

    @PostMapping(path = "/items")
    String createMessage(@RequestBody Items item){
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

    @PutMapping(path = "/items/{id}")
    Items updateItem(@PathVariable int id, @RequestBody Items request){
        Items item = itemsRepository.findById(id);
        if(item == null)
            return null;
        request.setId(id);
        itemsRepository.save(request);
        return itemsRepository.findById(id);
    }

    @DeleteMapping(path = "/items/{id}")
    String deleteItem(@PathVariable int id){
        Items item = itemsRepository.findById(id);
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
}
